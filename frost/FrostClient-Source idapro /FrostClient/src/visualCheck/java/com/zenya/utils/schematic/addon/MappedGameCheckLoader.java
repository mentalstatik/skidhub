package com.zenya.utils.schematic.addon;

import java.net.*;
import java.nio.file.*;
import org.objectweb.asm.*;

/** Test-only equivalent of the package access repair required by named Minecraft mappings. */
public final class MappedGameCheckLoader extends URLClassLoader {
    private MappedGameCheckLoader(URL[] urls) { super(urls,ClassLoader.getPlatformClassLoader()); }
    @Override protected Class<?> findClass(String name) throws ClassNotFoundException {
        if(!name.startsWith("net.minecraft."))return super.findClass(name);
        var resource=findResource(name.replace('.','/')+".class");
        if(resource==null)throw new ClassNotFoundException(name);
        try(var input=resource.openStream()) {
            var writer=new ClassWriter(0);
            new ClassReader(input).accept(new ClassVisitor(Opcodes.ASM9,writer) {
                private int accessible(int access) {
                    return (access&Opcodes.ACC_PRIVATE)==0?(access&~Opcodes.ACC_PROTECTED)|Opcodes.ACC_PUBLIC:access;
                }
                @Override public void visit(int version,int access,String name,String signature,String parent,String[] interfaces) {
                    super.visit(version,accessible(access),name,signature,parent,interfaces);
                }
                @Override public FieldVisitor visitField(int access,String name,String descriptor,String signature,Object value) {
                    return super.visitField(accessible(access),name,descriptor,signature,value);
                }
                @Override public MethodVisitor visitMethod(int access,String name,String descriptor,String signature,String[] exceptions) {
                    return super.visitMethod(name.equals("<clinit>")?access:accessible(access),name,descriptor,signature,exceptions);
                }
                @Override public void visitInnerClass(String name,String outer,String inner,int access) {
                    super.visitInnerClass(name,outer,inner,accessible(access));
                }
            },0);
            byte[] bytes=writer.toByteArray();return defineClass(name,bytes,0,bytes.length);
        }catch(java.io.IOException ex){throw new ClassNotFoundException(name,ex);}
    }
    public static void main(String[] args) throws Exception {
        var urls=new java.util.ArrayList<URL>();
        for(String entry:System.getProperty("java.class.path").split(java.io.File.pathSeparator))urls.add(Path.of(entry).toUri().toURL());
        try(var loader=new MappedGameCheckLoader(urls.toArray(URL[]::new))) {
            Thread.currentThread().setContextClassLoader(loader);
            try {loader.loadClass("com.zenya.utils.schematic.addon.BuildStateCheck").getMethod("main",String[].class).invoke(null,(Object)new String[0]);}
            catch(java.lang.reflect.InvocationTargetException ex){throw new AssertionError("Real block-state checks failed",ex.getCause());}
        }
    }
}
