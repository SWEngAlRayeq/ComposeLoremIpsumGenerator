package app.lorem_ipsum_generator.domain.usecase

import app.lorem_ipsum_generator.domain.model.Ipsum
import app.lorem_ipsum_generator.domain.repo.IpsumRepository
import javax.inject.Inject

class GetIpsumUseCase @Inject constructor(
    private val repository: IpsumRepository
) {
    suspend operator fun invoke(): Ipsum = repository.getLoremIpsum()
}