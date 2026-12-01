# Teddy-UI — Security & Privacy Hygiene

## Repository exposure

- Repository visibility was checked on 2026-12-01 and was **Public**.
- Treat every tracked file, documentation page, issue, and commit metadata as publicly readable.
- Keep private planning, personal contact details, credentials, signing material, device identifiers, and private operational notes out of this repository unless there is a clear project need and the information is safe to publish.
- This document is a lightweight repository hygiene guide, not a claim that a full security audit or automated secret scan has been completed.

## Never commit

- API keys, access tokens, passwords, OAuth client secrets, private keys, or service-account credentials.
- Android signing keystores and passwords.
- Local machine configuration such as `local.properties`, private `.env` files, and local credential properties.
- Personal data, private email addresses, account identifiers, or device-specific logs unless explicitly required and approved.

The root `.gitignore` excludes common local secret/configuration and signing-file patterns. Ignore rules do not remove files already tracked; check staged changes before every commit.

## If a secret is exposed

1. Revoke or rotate the exposed credential immediately; deleting the file is not sufficient.
2. Remove the secret from the current source and replace it with a secure local or managed configuration.
3. Assess Git history, releases, forks, caches, and logs for exposure.
4. Consider history rewriting only with a coordinated plan because it changes commit IDs and can disrupt collaborators.
5. Verify the replacement credential is not committed.

## Commit identity privacy

Git commit author/committer metadata can expose the configured email address even when no email appears in source files. Use GitHub's private `noreply` email for future commits if you do not want your personal email public. Previously published commit metadata remains visible unless history is rewritten.

## Public-repository review checklist

- [ ] Repository visibility is intentional.
- [ ] No credentials, private keys, or signing files are staged/tracked.
- [ ] No personal/private information is present in source, docs, issues, or logs.
- [ ] Commit author email privacy is configured as intended.
- [ ] Any secret exposure has been revoked/rotated, not merely deleted.
- [ ] Public documentation contains only information useful to maintainers/users.

## Audit scope note

The repository tree and current tracked source/documentation were reviewed on 2026-12-01. Keyword searches found no matching secret strings or private-key marker in indexed files. This is not a guarantee: code search can miss encoded, renamed, binary, historical, or unindexed secrets. Review future changes and Git history separately when warranted.
