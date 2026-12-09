#!/usr/bin/env groovy

def call() {
  String jobName = env.JOB_NAME;
  if (jobName) {
//    echo "JOB_NAME = ${jobName}"
    def idx = jobName.lastIndexOf('/')
    def cloudName =  (idx > 0) ? jobName.substring(idx + 1) : jobName
//    echo "cloudName = ${cloudName}"
    return cloudName
  }
}
