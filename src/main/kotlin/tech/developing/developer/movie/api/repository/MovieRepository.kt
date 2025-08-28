package tech.developing.developer.movie.api.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import tech.developing.developer.movie.api.model.entities.Movie

@Repository
interface MovieRepository: JpaRepository<Movie, Int> {

}