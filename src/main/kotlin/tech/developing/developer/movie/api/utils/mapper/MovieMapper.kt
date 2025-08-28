package tech.developing.developer.movie.api.utils.mapper

import tech.developing.developer.movie.api.model.dto.MovieDTO
import tech.developing.developer.movie.api.model.entities.Movie

class MovieMapper: Mapper<MovieDTO, Movie> {
    override fun fromEntity(entity: Movie): MovieDTO = MovieDTO(
        entity.id,
        entity.name,
        entity.rating
    )

    override fun toEntity(domain: MovieDTO): Movie = Movie(
        domain.id,
        domain.name,
        domain.rating
    )
}