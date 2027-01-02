import { useState, type FormEvent } from 'react'
import type { Movie, MovieInput } from '../types/movie'

interface Props {
  initial: Movie | null
  onSubmit: (input: MovieInput) => Promise<void>
  onCancel: () => void
}

const empty: MovieInput = {
  title: '',
  duration: '',
  language: '',
  releaseDate: '',
  genre: '',
  description: '',
  poster_url: '',
}

const inputClass =
  'w-full rounded-lg border border-slate-300 px-3 py-2 text-sm focus:border-indigo-500 focus:outline-none'

export default function MovieForm({ initial, onSubmit, onCancel }: Props) {
  const [form, setForm] = useState<MovieInput>(initial ? { ...empty, ...initial } : empty)
  const [saving, setSaving] = useState(false)

  const set = (key: keyof MovieInput, value: string) =>
    setForm((f) => ({ ...f, [key]: value }))

  async function handleSubmit(e: FormEvent) {
    e.preventDefault()
    setSaving(true)
    try {
      await onSubmit(form)
      if (!initial) setForm(empty)
    } finally {
      setSaving(false)
    }
  }

  return (
    <form
      onSubmit={handleSubmit}
      className="grid gap-3 rounded-xl bg-white p-4 shadow md:grid-cols-2"
    >
      <h2 className="text-lg font-semibold md:col-span-2">{initial ? 'Edit movie' : 'Add movie'}</h2>
      <input className={inputClass} placeholder="Title *" required value={form.title} onChange={(e) => set('title', e.target.value)} />
      <input className={inputClass} placeholder="Duration * (e.g. 2h 15m)" required value={form.duration} onChange={(e) => set('duration', e.target.value)} />
      <input className={inputClass} placeholder="Language" value={form.language ?? ''} onChange={(e) => set('language', e.target.value)} />
      <input className={inputClass} placeholder="Genre" value={form.genre ?? ''} onChange={(e) => set('genre', e.target.value)} />
      <input className={inputClass} type="date" required value={form.releaseDate} onChange={(e) => set('releaseDate', e.target.value)} />
      <input className={inputClass} placeholder="Poster URL" value={form.poster_url ?? ''} onChange={(e) => set('poster_url', e.target.value)} />
      <textarea className={`${inputClass} md:col-span-2`} rows={3} placeholder="Description" value={form.description ?? ''} onChange={(e) => set('description', e.target.value)} />
      <div className="flex gap-2 md:col-span-2">
        <button
          disabled={saving}
          className="rounded-lg bg-indigo-600 px-4 py-2 text-sm text-white hover:bg-indigo-500 disabled:opacity-50"
        >
          {saving ? 'Saving...' : initial ? 'Save changes' : 'Add movie'}
        </button>
        {initial && (
          <button
            type="button"
            onClick={onCancel}
            className="rounded-lg border border-slate-300 px-4 py-2 text-sm hover:bg-slate-100"
          >
            Cancel
          </button>
        )}
      </div>
    </form>
  )
}
