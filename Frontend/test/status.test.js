import test from 'node:test'
import assert from 'node:assert/strict'
import { health } from '../src/status.js'

test('only accepts a successful UP response', async () => {
  assert.equal(await health(Response.json({ status: 'UP' })), true)
  assert.equal(await health(Response.json({ status: 'DOWN' })), false)
  assert.equal(await health(new Response('', { status: 503 })), false)
})
