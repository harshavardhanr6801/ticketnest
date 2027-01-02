import { useCallback, useEffect, useState } from 'react'
import { createMovie, deleteMovie, getMovies, updateMovie } from '../api/movieApi'
import MovieCard from '../components/MovieCard'
import MovieForm from '../components/MovieForm'
import type { Movie, MovieInput } from '../types/movie'

export default function CatalogPage() {
  const [movies, setMovies] = useState<Movie[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)
  const [editing, setEditing] = useState<Movie | null>(null)

  const load = useCallback(async () => {
    try {
      setMovies(await getMovies())
      setError(null)
    } catch (e) {
      setError(e instanceof Error ? e.message : 'Failed to load movies')
    } finally {
      setLoading(false)
    }
  }, [])

  useEffect(() => {
    load()
  }, [load])

  async function run(action: () => Promise<unknown>) {
    try {
      await action()
      setEditing(null)
      await load()
    } catch (e) {
      setError(e instanceof Error ? e.message : 'Request failed')
    }
  }

  const handleSubmit = (input: MovieInput) =>
    run(() => (editing ? updateMovie(editing.id, input) : createMovie(input)))

  return (
    <div className="min-h-screen bg-slate-100">
      <header className="bg-slate-900 px-6 py-4 text-white">
        <h1 className="text-2xl font-bold">TicketNest Catalog</h1>
      </header>
      <main className="mx-auto max-w-6xl space-y-6 p-6">
        <MovieForm
          key={editing?.id ?? 'new'}
          initial={editing}
          onSubmit={handleSubmit}
          onCancel={() => setEditing(null)}
        />
        {error && <div className="rounded-lg bg-red-100 p-3 text-sm text-red-700">{error}</div>}
        {loading ? (
          <p className="text-slate-500">Loading...</p>
        ) : movies.length === 0 ? (
          <p className="text-slate-500">No movies yet. Add one above.</p>
        ) : (
          <div className="grid gap-6 sm:grid-cols-2 lg:grid-cols-4">
            {movies.map((m) => (
              <MovieCard
                key={m.id}
                movie={m}
                onEdit={setEditing}
                onDelete={(id) => run(() => deleteMovie(id))}
              />
            ))}
          </div>
        )}
      </main>
    </div>
  )
}
