package com.norbel.basededatos.data

import kotlinx.coroutines.flow.Flow

class ArticuloRepository(private val dao: ArticuloDao) {

    suspend fun insertar(articulo: Articulo): Long = dao.insertar(articulo)

    suspend fun buscarPorCodigo(codigo: Int): Articulo? = dao.buscarPorCodigo(codigo)

    suspend fun actualizar(articulo: Articulo): Int = dao.actualizar(articulo)

    suspend fun eliminarPorCodigo(codigo: Int): Int = dao.eliminarPorCodigo(codigo)

    fun listarTodos(): Flow<List<Articulo>> = dao.listarTodos()
}