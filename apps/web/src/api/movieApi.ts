import type { Movie, MovieInput } from '../types/movie'

const BASE = `${import.meta.env.VITE_API_URL ?? 'http://localhost:8080'}/movie`

async function request<T>(url: string, options?: RequestInit): Promise<T> {
  const res = await fetch(url, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  })
  if (!res.ok) {
    let message = `Request failed (${res.status})`
    try {
      const body = await res.json()
      message = body.message ?? body.error ?? message
    } catch {
      /* no JSON body */
    }
    throw new Error(message)
  }
  return (res.status === 204 ? undefined : await res.json()) as T
}

export const getMovies = () => request<Movie[]>(BASE)

export const createMovie = (input: MovieInput) =>
  request<Movie>(BASE, { method: 'POST', body: JSON.stringify(input) })

export const updateMovie = (id: number, input: MovieInput) =>
  request<Movie>(`${BASE}/${id}`, { method: 'PUT', body: JSON.stringify(input) })

export const deleteMovie = (id: number) =>
  request<void>(`${BASE}/${id}`, { method: 'DELETE' })
