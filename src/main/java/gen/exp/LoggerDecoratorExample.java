package gen.exp;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

// Logger annotation
@Retention(RetentionPolicy.RUNTIME)
@interface Logger {}

// Logger handler for method invocation
class LoggerHandler implements InvocationHandler {
    private final Object target;

    public LoggerHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("Calling " + method.getName() + " with " + java.util.Arrays.toString(args));
        return method.invoke(target, args);
    }
}

// Interface for operations
interface MathOperations {
    int add(int a, int b);
    int multiply(int a, int b);
}

// Implementation of operations
class MathOperationsImpl implements MathOperations {
    @Logger
    public int add(int a, int b) {
        return a + b;
    }

    @Logger
    public int multiply(int a, int b) {
        return a * b;
    }
}

// Main class to use the proxy
public class LoggerDecoratorExample {
    public static void main(String[] args) {
        MathOperations original = new MathOperationsImpl();
        MathOperations proxyInstance = (MathOperations) Proxy.newProxyInstance(
                MathOperations.class.getClassLoader(),
                new Class[]{MathOperations.class},
                new LoggerHandler(original)
        );

        int addResult = proxyInstance.add(3, 4);
        int multiplyResult = proxyInstance.multiply(4, 5);

        System.out.println("Addition Result: " + addResult);
        System.out.println("Multiplication Result: " + multiplyResult);
    }
}
