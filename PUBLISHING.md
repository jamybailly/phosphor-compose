# Publishing to Maven Central

Only `:phosphor-compose` is published (`com.jamybailly:phosphor-compose`). `:generator` and `:showcase:*` have no publish
plugin. Publication uses the [vanniktech maven-publish plugin](https://vanniktech.github.io/gradle-maven-publish-plugin/)
towards the Central Portal; releases are uploaded but **not** released automatically (`automaticRelease = false`): a human
presses "Publish" on https://central.sonatype.com after checking the deployment.

## One-time setup (maintainer)

1. Create an account on https://central.sonatype.com and register the namespace `com.jamybailly`. Prove the domain with the
   DNS TXT record the portal gives on `jamybailly.com`.
2. Create a user token (Account › Generate User Token): a username and a password.
3. Create a dedicated GPG signing key (no expiry longer than needed), publish its public key to `keys.openpgp.org`, and
   export the private key in ASCII armour.
4. Add these repository secrets on GitHub (never in a file of the repo):
   `MAVEN_CENTRAL_USERNAME`, `MAVEN_CENTRAL_PASSWORD`, `SIGNING_KEY` (armoured private key), `SIGNING_KEY_ID`
   (last 8 hex characters), `SIGNING_KEY_PASSWORD`.
5. Make the repository public.

## Releasing a version

1. Set `VERSION_NAME` in `gradle.properties` (and `PHOSPHOR_VERSION` if the icons changed), update the README table.
2. Merge, then tag `vX.Y.Z`. The release workflow (to add with the first release) runs on the Mac mini, because the iOS
   artefacts need Xcode:

   ```
   ORG_GRADLE_PROJECT_mavenCentralUsername=$MAVEN_CENTRAL_USERNAME \
   ORG_GRADLE_PROJECT_mavenCentralPassword=$MAVEN_CENTRAL_PASSWORD \
   ORG_GRADLE_PROJECT_signingInMemoryKey=$SIGNING_KEY \
   ORG_GRADLE_PROJECT_signingInMemoryKeyId=$SIGNING_KEY_ID \
   ORG_GRADLE_PROJECT_signingInMemoryKeyPassword=$SIGNING_KEY_PASSWORD \
   ./gradlew :phosphor-compose:publishToMavenCentral --no-configuration-cache
   ```
3. Check the deployment on the Central Portal, then publish it.

## Local check

`./gradlew :phosphor-compose:publishToMavenLocal` builds every artefact unsigned into `~/.m2` (Apple artefacts only on a
Mac).
