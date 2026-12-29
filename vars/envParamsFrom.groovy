#!/usr/bin/env groovy

def call(String envFile, ArrayList<String> paramNames = null)
{
    def propVals = paramsFrom(envFile, paramNames)
    if (propVals == null) {
        return null
    }

    paramNames.each { v ->
        def val = v.toString()
        if (! propVals.containsKey(val)) {
            error("envParamsFrom() failed. Paramater ${val} not found")
            return
        }
        env[val] = propVals[val]
    }

    return propVals
}
