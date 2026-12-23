export async function health(response) {
  return response.ok && (await response.json()).status === 'UP'
}
