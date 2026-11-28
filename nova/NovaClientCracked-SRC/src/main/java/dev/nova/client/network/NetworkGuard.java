package dev.nova.client.network;

import java.awt.Desktop;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.DatagramSocket;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.channels.NetworkChannel;
import java.util.concurrent.CompletableFuture;

/** This mod's web requests are disabled, including requests to local services. */
public final class NetworkGuard {
    private NetworkGuard() {}

    private static IOException disabled() {
        return new IOException("Web requests are disabled in this build");
    }

    public static void check(URI uri) throws IOException {
        throw disabled();
    }

    public static <T> HttpResponse<T> send(HttpClient client, HttpRequest request,
            HttpResponse.BodyHandler<T> handler) throws IOException, InterruptedException {
        throw disabled();
    }

    public static <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpClient client,
            HttpRequest request, HttpResponse.BodyHandler<T> handler) {
        return CompletableFuture.failedFuture(disabled());
    }

    public static <T> CompletableFuture<HttpResponse<T>> sendAsync(HttpClient client,
            HttpRequest request, HttpResponse.BodyHandler<T> handler,
            HttpResponse.PushPromiseHandler<T> pushHandler) {
        return CompletableFuture.failedFuture(disabled());
    }

    public static URLConnection openConnection(URL url) throws IOException {
        throw disabled();
    }

    public static URLConnection openConnection(URL url, Proxy proxy) throws IOException {
        throw disabled();
    }

    public static InputStream openStream(URL url) throws IOException {
        throw disabled();
    }

    public static Process start(ProcessBuilder process) throws IOException {
        throw new IOException("Subprocess launches are disabled");
    }

    public static void browse(Desktop desktop, URI uri) throws IOException {
        throw disabled();
    }

    private static boolean sensitiveClass(Class<?> type) {
        String name = type.getName();
        return name.startsWith("java.net.") || name.startsWith("javax.net.")
            || name.startsWith("com.sun.net.httpserver.")
            || HttpClient.class.isAssignableFrom(type) || URLConnection.class.isAssignableFrom(type)
            || Socket.class.isAssignableFrom(type) || DatagramSocket.class.isAssignableFrom(type)
            || NetworkChannel.class.isAssignableFrom(type) || ClassLoader.class.isAssignableFrom(type)
            || ProcessBuilder.class.isAssignableFrom(type) || Runtime.class.isAssignableFrom(type);
    }

    public static Object invoke(Method method, Object receiver, Object[] arguments)
            throws IllegalAccessException, InvocationTargetException {
        String name = method.getName();
        if (sensitiveClass(method.getDeclaringClass())
            || receiver != null && sensitiveClass(receiver.getClass())
            || method.getDeclaringClass() == Method.class && name.equals("invoke")
            || method.getDeclaringClass() == Constructor.class && name.equals("newInstance")
            || method.getDeclaringClass() == Desktop.class && name.equals("browse")
            || method.getDeclaringClass() == System.class && (name.equals("load") || name.equals("loadLibrary")))
            throw new InvocationTargetException(disabled());
        return method.invoke(receiver, arguments);
    }

    public static Object construct(Constructor<?> constructor, Object[] arguments)
            throws IllegalAccessException, InstantiationException, InvocationTargetException {
        if (sensitiveClass(constructor.getDeclaringClass()))
            throw new InvocationTargetException(disabled());
        return constructor.newInstance(arguments);
    }
}
