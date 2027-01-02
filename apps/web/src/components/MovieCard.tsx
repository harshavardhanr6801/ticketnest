import type { Movie } from '../types/movie'

interface Props {
  movie: Movie
  onEdit: (movie: Movie) => void
  onDelete: (id: number) => void
}

export default function MovieCard({ movie, onEdit, onDelete }: Props) {
  return (
    <div className="flex flex-col overflow-hidden rounded-xl bg-white shadow transition hover:shadow-lg">
      {movie.poster_url ? (
        <img src={movie.poster_url} alt={movie.title} className="h-64 w-full object-cover" />
      ) : (
        <div className="flex h-64 items-center justify-center bg-slate-200 text-slate-400">
          No poster
        </div>
      )}
      <div className="flex flex-1 flex-col gap-2 p-4">
        <h3 className="text-lg font-semibold text-slate-900">{movie.title}</h3>
        <div className="flex flex-wrap gap-2 text-xs">
          {movie.genre && (
            <span className="rounded-full bg-indigo-100 px-2 py-1 text-indigo-700">{movie.genre}</span>
          )}
          {movie.language && (
            <span className="rounded-full bg-emerald-100 px-2 py-1 text-emerald-700">{movie.language}</span>
          )}
          <span className="rounded-full bg-slate-100 px-2 py-1 text-slate-700">{movie.duration}</span>
        </div>
        <p className="text-xs text-slate-500">Release: {movie.releaseDate}</p>
        {movie.description && (
          <p className="line-clamp-3 text-sm text-slate-600">{movie.description}</p>
        )}
        <div className="mt-auto flex gap-2 pt-2">
          <button
            onClick={() => onEdit(movie)}
            className="flex-1 rounded-lg bg-slate-900 px-3 py-1.5 text-sm text-white hover:bg-slate-700"
          >
            Edit
          </button>
          <button
            onClick={() => window.confirm(`Delete "${movie.title}"?`) && onDelete(movie.id)}
            className="flex-1 rounded-lg bg-red-600 px-3 py-1.5 text-sm text-white hover:bg-red-500"
          >
            Delete
          </button>
        </div>
      </div>
    </div>
  )
}
