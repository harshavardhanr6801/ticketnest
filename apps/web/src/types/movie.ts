export interface Movie {
  id: number
  title: string
  duration: string
  language: string | null
  releaseDate: string
  genre: string | null
  description: string | null
  poster_url: string | null
}

export type MovieInput = Omit<Movie, 'id'>
