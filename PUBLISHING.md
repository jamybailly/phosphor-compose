# Publishing to Maven Central

Only `:phosphor-compose` is published (`com.jamybailly:phosphor-compose`). `:generator` and `:showcase:*` have no publish
plugin. Publication uses the [vanniktech maven-publish plugin](https://vanniktech.github.io/gradle-maven-publish-plugin/)
towards the Central Portal. The `release` workflow uploads and signs a version when an `X.Y.Z` tag (no leading `v`) is pushed; the
deployment is **not** released automatically: a human checks it and presses "Publish" on https://central.sonatype.com.

## One-time setup (maintainer)

### 1. Central Portal account and namespace

1. Sign in on https://central.sonatype.com (GitHub login is fine).
2. Namespaces › Add namespace › `com.jamybailly`. The portal shows a verification key.
3. Add a DNS `TXT` record on `jamybailly.com` whose value is that key, then press "Verify namespace". Remove the record
   once the namespace is verified.

### 2. Publishing token

Account › Generate User Token. Keep the username and password for step 4; they are shown once.

### 3. Signing key

One key signs everything published under this name on Maven Central, in any repository. Create it once:

```sh
gpg --quick-generate-key "Jamy Bailly (Maven Central signing) <jamy.bailly.dev@gmail.com>" rsa4096 sign 3y
KEY=$(gpg --list-secret-keys --with-colons "Maven Central signing" | awk -F: '/^fpr/ {print $10; exit}')
echo "$KEY"
gpg --keyserver keyserver.ubuntu.com --send-keys "$KEY"
gpg --keyserver keys.openpgp.org --send-keys "$KEY"
```

Central checks the signatures against these public key servers. keys.openpgp.org also e-mails a link to publish the
address; the key works without it. GnuPG stores a revocation certificate in `~/.gnupg/openpgp-revocs.d/`: keep a copy
with the key backup (password manager), off this machine.

### 4. GitHub environment and secrets

The secrets live in an environment that only `X.Y.Z` tags can use, so no branch or pull request can read them:

```sh
gh api -X PUT repos/jamybailly/phosphor-compose/environments/maven-central \
  -F "deployment_branch_policy[protected_branches]=false" -F "deployment_branch_policy[custom_branch_policies]=true"
gh api -X POST repos/jamybailly/phosphor-compose/environments/maven-central/deployment-branch-policies \
  -f name='[0-9]*.[0-9]*.[0-9]*' -f type=tag
gh secret set MAVEN_CENTRAL_USERNAME --env maven-central --repo jamybailly/phosphor-compose
gh secret set MAVEN_CENTRAL_PASSWORD --env maven-central --repo jamybailly/phosphor-compose
gpg --armor --export-secret-keys "$KEY" | gh secret set SIGNING_KEY --env maven-central --repo jamybailly/phosphor-compose
gh secret set SIGNING_KEY_PASSWORD --env maven-central --repo jamybailly/phosphor-compose
```

Each `gh secret set` without a pipe asks for the value; nothing is written to the shell history or to a file. `KEY` comes
from step 3; in a new shell, set it again with the `KEY=$(...)` line. Another repository published to Maven Central gets
the same four secrets in its own environment.

### 5. Make the repository public

Settings › General › Change visibility. Then Settings › Actions › General › "Fork pull request workflows from outside
collaborators": **Require approval for all outside collaborators**. Self-hosted jobs already skip forks.

## Releasing a version

1. On a branch, set `VERSION_NAME` in `gradle.properties` (and `PHOSPHOR_VERSION` if the icons changed), update the
   versions table in the README, open a PR and merge it.
2. Tag `main` and push the tag:

   ```sh
   git checkout main && git pull
   git tag -s 0.1.0 -m "0.1.0" && git push origin 0.1.0
   ```
3. The `release` workflow runs on the Mac mini: it checks the tag matches `VERSION_NAME`, builds and tests, uploads
   the signed artefacts, and creates the GitHub release.
4. On https://central.sonatype.com › Deployments, check the deployment is "Validated", then press "Publish". The
   version appears on Maven Central within about 30 minutes.

## Local check

`./gradlew :phosphor-compose:publishToMavenLocal` builds every artefact unsigned into `~/.m2` (Apple artefacts only on a
Mac).
