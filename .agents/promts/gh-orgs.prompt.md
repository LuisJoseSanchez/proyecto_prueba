---
name: gh-orgs
description: This prompt is used to list all the organizations a GitHub user belongs to.
agent: agent
model: GPT-4.1 (copilot)
tools: [execute, read, search, web]
---
Dame la lista de todos los equipos a los que pertenece el usuario de GitHub `luisjosesanchez`.
Para cada organización, dame el nombre, la descripción, el enlace y el número de miembros.
Usa la herramienta #tool:github/get_teams para obtener esta información.