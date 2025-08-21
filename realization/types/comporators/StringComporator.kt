package realization.types.comparators

import realization.types.StringType

class StringComporator : Comporator {
    override fun compare(o1: Any?, o2: Any?): Float {
        return (o1 as StringType).getStringValue().compareTo((o2 as StringType).getStringValue()).toFloat()
    }
}
