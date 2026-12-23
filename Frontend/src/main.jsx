import { useState, useEffect } from 'react'
import { createRoot } from 'react-dom/client'
import { health } from './status.js'
import './style.css'

const api = import.meta.env.VITE_API_URL || 'http://localhost:8080'

function App() {
  const [status, setStatus] = useState('Checking')
  async function refresh() {
    setStatus('Checking')
    try {
      const response = await fetch(api + '/api/health', {
        cache: 'no-store', signal: AbortSignal.timeout(90000)
      })
      setStatus(await health(response) ? 'Connected' : 'Unavailable')
    } catch {
      setStatus('Unavailable')
    }
  }
  useEffect(() => { refresh() }, [])
  return <main>
    <header>◉ &nbsp; SmartAlert</header>
    <h1>Service status</h1>
    <section>
      <strong>Spring Boot API</strong>
      <span role="status" className={status}>● &nbsp;{status}</span>
    </section>
    <p>{status === 'Checking' ? 'The first connection can take a minute.' :
      status === 'Connected' ? 'The API responded to the health check.' :
      'Check the API address and make sure the server is running.'}</p>
    <button disabled={status === 'Checking'} onClick={refresh}>Check again</button>
  </main>
}

createRoot(document.getElementById('root')).render(<App />)
