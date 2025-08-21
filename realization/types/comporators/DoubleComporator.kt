package realization.types.comparators

import realization.types.DoubleType

class DoubleComporator : Comporator {
    override fun compare(o1: Any?, o2: Any?): Float {
        return ((o1 as DoubleType).getDoubleValue() - (o2 as DoubleType).getDoubleValue()).toFloat()
    }
}
