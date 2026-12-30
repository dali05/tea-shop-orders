#!/usr/bin/env bash
set -euo pipefail
# The X-ray: looks for known weaknesses (CVE) of level CRITICAL in the image of a commit.
# Use: ci/scan.sh <commit>
# One critical weakness = exit code 1 = the job is red. Exceptions: the file .trivyignore.
commit="$1"
image="${IMAGE:-ghcr.io/${GITHUB_REPOSITORY,,}}"
# A file, not the Docker socket: the same line works on GitHub, GitLab and at home.
docker save -o image.tar "$image:$commit"
docker run --rm -v "$PWD:/work" -w /work aquasec/trivy:0.77.0 image --input image.tar \
  --severity CRITICAL --scanners vuln --exit-code 1
