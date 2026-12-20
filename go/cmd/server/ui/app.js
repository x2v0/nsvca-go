// nsvca-go — vanilla JS (без фреймворков)
// Демонстрирует паттерн: Go-сервер в APK + vanilla фронтенд.

async function callApi(path) {
  try {
    const res = await fetch(path);
    if (!res.ok) throw new Error('HTTP ' + res.status);
    return await res.json();
  } catch (e) {
    return { error: String(e) };
  }
}

document.getElementById('btn-hello').addEventListener('click', async () => {
  const out = document.getElementById('out-hello');
  out.textContent = '...';
  out.textContent = JSON.stringify(await callApi('/api/hello'), null, 2);
});

document.getElementById('btn-info').addEventListener('click', async () => {
  const out = document.getElementById('out-info');
  out.textContent = '...';
  out.textContent = JSON.stringify(await callApi('/api/info'), null, 2);
});

// При загрузке — сразу показать /api/info
window.addEventListener('load', async () => {
  const out = document.getElementById('out-info');
  out.textContent = JSON.stringify(await callApi('/api/info'), null, 2);
});
