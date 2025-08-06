package app.lorem_ipsum_generator.data.repo_impl

import app.lorem_ipsum_generator.data.remote.IpsumApi
import app.lorem_ipsum_generator.domain.model.Ipsum
import app.lorem_ipsum_generator.domain.repo.IpsumRepository
import javax.inject.Inject

class IpsumRepositoryImpl @Inject constructor(
    private val api: IpsumApi
) : IpsumRepository {
    override suspend fun getLoremIpsum(): Ipsum {
        val text = api.getLoremIpsum().joinToString("\n\n")
        return Ipsum(content = text)
    }
}