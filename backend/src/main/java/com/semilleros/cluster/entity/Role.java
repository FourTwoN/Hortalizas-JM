package com.semilleros.cluster.entity;

public enum Role {
    ADMIN,      // Acceso completo a todos los datos
    TECNICO,    // Acceso completo a todos los datos (igual que ADMIN)
    PRODUCTOR   // Vista ofuscada, solo puede ver/editar sus propios datos
}
