#!/usr/bin/env groovy

def call(String envFile, ArrayList<String> paramNames = null)
{
    if (! fileExists(envFile)) {
        error("paramsFrom() failed. File ${envFile} not found")
        return null
    }

    boolean isEmpty = (paramNames == null) || (paramNames.size() == 0)
    Properties propvals = new Properties()
    def props = readProperties file: envFile

    String errorMsg = null
    if (! isEmpty) {
        paramNames.each { v ->
            def val = v.toString()
            if (! props.containsKey(val)) {
                errorMsg = "paramsFrom() failed. Paramater ${val} not found"
                return
            }
        }
    }
    if (errorMsg != null) {
        error(errorMsg)
        return null
    }

    props.each { k,v ->
        if (isEmpty || paramNames.contains(k)) {
            def val = v.toString()
            def chr = val.substring(0, 1)
            if (chr == "'" || chr == '"') {
              if (val.length() == 2) {
                  val = ''
              }
              else {
                 val = val.substring(1, val.length()-1)
              }
            }
            propvals[k] = val
        }
    }

    return propvals
}
