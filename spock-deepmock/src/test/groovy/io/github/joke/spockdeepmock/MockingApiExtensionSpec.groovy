package io.github.joke.spockdeepmock

import org.spockframework.runtime.InvalidSpecException
import spock.lang.Specification
import spock.lang.Tag
import spock.mock.MockingApi

@Tag('unit')
class MockingApiExtensionSpec extends Specification {

    static Closure block = { }

    def "every overload rejects a call that the compiler did not rewrite"() {
        MockingApi api = Mock()

        when:
        attempt(api)

        then:
        thrown(InvalidSpecException)
        0 * _

        where:
        attempt << [
            { MockingApi mocking -> MockingApiExtension.DeepMock(mocking) },
            { MockingApi mocking -> MockingApiExtension.DeepMock(mocking, [name: 'x']) },
            { MockingApi mocking -> MockingApiExtension.DeepMock(mocking, String) },
            { MockingApi mocking -> MockingApiExtension.DeepMock(mocking, [name: 'x'], String) },
            { MockingApi mocking -> MockingApiExtension.DeepMock(mocking, block) },
            { MockingApi mocking -> MockingApiExtension.DeepMock(mocking, [name: 'x'], block) },
            { MockingApi mocking -> MockingApiExtension.DeepMock(mocking, String, block) },
            { MockingApi mocking -> MockingApiExtension.DeepMock(mocking, [name: 'x'], String, block) },
            { MockingApi mocking -> MockingApiExtension.GroovyDeepMock(mocking) },
            { MockingApi mocking -> MockingApiExtension.GroovyDeepMock(mocking, [name: 'x']) },
            { MockingApi mocking -> MockingApiExtension.GroovyDeepMock(mocking, String) },
            { MockingApi mocking -> MockingApiExtension.GroovyDeepMock(mocking, [name: 'x'], String) },
            { MockingApi mocking -> MockingApiExtension.GroovyDeepMock(mocking, block) },
            { MockingApi mocking -> MockingApiExtension.GroovyDeepMock(mocking, [name: 'x'], block) },
            { MockingApi mocking -> MockingApiExtension.GroovyDeepMock(mocking, String, block) },
            { MockingApi mocking -> MockingApiExtension.GroovyDeepMock(mocking, [name: 'x'], String, block) },
        ]
    }

    def "the utility class cannot be instantiated"() {
        def constructor = MockingApiExtension.declaredConstructors[0]
        constructor.accessible = true

        when:
        constructor.newInstance()

        then:
        def e = thrown(java.lang.reflect.InvocationTargetException)
        0 * _

        expect:
        e.cause instanceof UnsupportedOperationException
    }

    def "the rejection explains that the compiler did not rewrite the call"() {
        expect:
        MockingApiExtension.invalidMockCreation().message.contains('The compiler did not rewrite this call')
    }
}
