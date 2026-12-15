package io.github.joke.spockdeepmock

import org.spockframework.runtime.InvalidSpecException
import spock.lang.Specification
import spock.lang.Tag

@Tag('unit')
class DeepMockCombinationsSpec extends Specification {

    // The class argument is the combination under test, so DeclareMockWithExplicitType is disabled on those lines.
    // The closure forms are the configuration Mock accepts, not interactions, so AvoidMockInitializerClosure is disabled.

    def "no arguments"() {
        Sample mock = DeepMock()

        expect:
        mock instanceof Sample
    }

    def "map"() {
        Sample mock = DeepMock(name: 'x')

        expect:
        mock instanceof Sample
    }

    def "class"() {
        Sample mock = DeepMock(Sample) //codenarc-disable-line DeclareMockWithExplicitType

        expect:
        mock instanceof Sample
    }

    def "map and class"() {
        Sample mock = DeepMock(name: 'x', Sample) //codenarc-disable-line DeclareMockWithExplicitType

        expect:
        mock instanceof Sample
    }

    def "closure"() {
        Sample mock = DeepMock { } //codenarc-disable-line AvoidMockInitializerClosure

        expect:
        mock instanceof Sample
    }

    def "map and closure"() {
        Sample mock = DeepMock(name: 'x') { } //codenarc-disable-line AvoidMockInitializerClosure

        expect:
        mock instanceof Sample
    }

    def "class and closure"() {
        Sample mock = DeepMock(Sample) { } //codenarc-disable-line AvoidMockInitializerClosure,DeclareMockWithExplicitType

        expect:
        mock instanceof Sample
    }

    def "map, class and closure"() {
        Sample mock = DeepMock(name: 'x', Sample) { } //codenarc-disable-line AvoidMockInitializerClosure,DeclareMockWithExplicitType

        expect:
        mock instanceof Sample
    }

    def "class held in a variable"() {
        def type = Sample
        Sample mock = DeepMock(type)

        expect:
        mock instanceof Sample
    }

    def "untyped Mock() cannot infer its type, as for DeepMock()"() {
        when:
        Mock()

        then:
        thrown(InvalidSpecException)
        0 * _
    }
}
