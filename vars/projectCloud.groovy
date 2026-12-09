#!/usr/bin/env groovy

/**
 * Match JOB_NAME suffix to Jenkins Kubernetes cloud suffix.
 *
 * Examples:
 *   JOB_NAME = "folder/build-prod"
 *   Cloud    = "Kubernetes-prod"
 *
 * Returns:
 *   "Kubernetes-prod" if suffixes match
 *   null if no match found
 */
import jenkins.model.Jenkins

def call() {
    final String defaultCloud = 'Kubernetes-prod'

    String jobName = env.JOB_NAME ?: ''

    String shortJobName = jobName.tokenize('/').last()
    String jobSuffix = shortJobName.substring(shortJobName.lastIndexOf('-') + 1)

    List<String> cloudNames = Jenkins.instance.clouds.collect { it.name }

//    echo "Available clouds: ${cloudNames}"
//    echo "JOB_NAME: ${jobName}"
//    echo "Job suffix: ${jobSuffix}"

    // Find matching cloud
    String matchingCloud = cloudNames.find { cloud ->
                                  int idx = cloud.lastIndexOf('-')
                                  idx >= 0 && cloud.substring(idx + 1) == jobSuffix
                           }
//    echo "Matched cloud: ${matchingCloud}"

    return matchingCloud ?: defaultCloud
}