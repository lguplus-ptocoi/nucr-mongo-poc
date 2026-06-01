package com.lguplus.ncube.nucr_poc

import spock.lang.Specification

class SampleSpec extends Specification {

    def "one plus one should be two"() {
        expect:
        1 + 1 == 2
    }

    def "should demonstrate Spock features"() {
        given:
        def list = [1, 2, 3]

        when:
        list.add(4)

        then:
        list.size() == 4
        list.last() == 4
    }
}
