package com.yurif.projeto.util;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;
import org.reflections.util.ConfigurationBuilder;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FabricaDeDaos {
    private static final Map<Class<?>, Object> daos = new HashMap<>();

    public static <T> T getDao(Class<T> tipo) {
        Object obj = daos.get(tipo);
        if (obj == null) {
            Reflections reflections = new Reflections(
                new ConfigurationBuilder()
                    .forPackage("com.yurif.projeto.dao.Impl")
                    .setScanners(Scanners.SubTypes)
            );

            Set<Class<? extends T>> implementacoes =
                    reflections.getSubTypesOf(tipo);

            if (implementacoes.size() != 1) {
                throw new RuntimeException(
                    "Deve haver uma e apenas uma classe que implementa a interface "
                            + tipo.getName());
            }

            Class<? extends T> classe = implementacoes.iterator().next();
            try {
                obj = classe.getConstructor().newInstance();
                daos.put(tipo, obj);
            } catch (InstantiationException | IllegalAccessException |
                     InvocationTargetException | NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        }
        return tipo.cast(obj);
    }
}
