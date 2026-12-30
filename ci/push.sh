#!/usr/bin/env bash
set -euo pipefail
# Sends the image of a commit to the registry. The login was done before, by the pipeline.
# Use: ci/push.sh <commit>
commit="$1"
image="${IMAGE:-ghcr.io/${GITHUB_REPOSITORY,,}}"
docker push "$image:$commit"
