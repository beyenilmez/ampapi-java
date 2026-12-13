# Setup

## Maven Central

1. Sign in to the [Central Portal](https://central.sonatype.com/).
2. Verify the [`com.bedirhanyenilmez` namespace](https://central.sonatype.org/register/namespace/).
3. Generate a [Portal publishing token](https://central.sonatype.org/publish/generate-portal-token/).
4. Prepare a GPG signing key and [publish its public key](https://central.sonatype.org/publish/requirements/gpg/).
5. Under **Settings → Secrets and variables → Actions**, add:

   | Secret | Value |
   | --- | --- |
   | `MAVEN_CENTRAL_USERNAME` | Portal token username |
   | `MAVEN_CENTRAL_PASSWORD` | Portal token password |
   | `MAVEN_SIGNING_KEY` | ASCII-armored private signing key, including headers and newlines |
   | `MAVEN_SIGNING_PASSWORD` | Key passphrase, if set |

## Release Please

1. Create a fine-grained PAT scoped to this repository with **Contents**, **Issues**, and **Pull requests** read/write access.
2. Add it as the `RELEASE_PLEASE_TOKEN` repository secret.

## Renovate

1. Create a fine-grained PAT scoped to this repository with **Contents**, **Issues**, **Pull requests**, **Commit statuses**, and **Workflows** read/write access.
2. Add it as `RENOVATE_TOKEN` under **Settings → Secrets and variables → Actions**.
