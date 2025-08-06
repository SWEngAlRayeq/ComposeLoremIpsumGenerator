package app.lorem_ipsum_generator.domain.repo

import app.lorem_ipsum_generator.domain.model.Ipsum

interface IpsumRepository {
    suspend fun getLoremIpsum(): Ipsum
}