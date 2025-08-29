package gen.exp;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

// Step 1: Create a custom annotation for logging
@Retention(RetentionPolicy.RUNTIME)
@interface Loggable {
}

// Step 2: Create a logging handler
class LoggingHandler implements InvocationHandler {
    private final Object target;

    public LoggingHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method.isAnnotationPresent(Loggable.class)) {
            System.out.println("Calling " + method.getName() + " with " + java.util.Arrays.toString(args));
        }
        return method.invoke(target, args);
    }
}

// Step 3: Create the methods to be logged

interface Interface {
    int add(int a, int b);
    int multiply(int a, int b);
}

class InterfaceImpl implements Interface {
    @Loggable
    public int add(int a, int b) {
        return a + b;
    }

    @Loggable
    public int multiply(int a, int b) {
        return a * b;
    }
}

// Step 4: Usage
public class Main {
    public static void main(String[] args) {
        InterfaceImpl mathOperations = (InterfaceImpl) Proxy.newProxyInstance(
                InterfaceImpl.class.getClassLoader(),
                new Class<?>[]{InterfaceImpl.class},
                new LoggingHandler(new InterfaceImpl())
        );

        int addResult = mathOperations.add(3, 4);
        int multiplyResult = mathOperations.multiply(4, 5);

        System.out.println("Add Result: " + addResult);
        System.out.println("Multiply Result: " + multiplyResult);
    }
}
