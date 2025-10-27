document.addEventListener('DOMContentLoaded', () => {
    const apiUrl = 'http://localhost:8080/api/projects'; // <-- Ajuste aquí
    const projectForm = document.getElementById('project-form');
    const projectList = document.getElementById('project-list');
    const projectIdInput = document.getElementById('project-id');
    const cancelEditButton = document.getElementById('cancel-edit');

    const getProjects = async () => {
        try {
            const response = await fetch(apiUrl);
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            const projects = await response.json();
            projectList.innerHTML = '';
            projects.forEach(project => {
                const tr = document.createElement('tr');
                tr.innerHTML = `
                    <td>${project.name}</td>
                    <td>${project.description}</td>
                    <td>${project.status}</td>
                    <td>${project.responsiblePerson}</td>
                    <td>
                        <button class="btn btn-sm btn-warning" onclick="editProject(${project.id}, '${project.name}', '${project.description}', '${project.status}', '${project.responsiblePerson}')">Edit</button>
                        <button class="btn btn-sm btn-danger" onclick="deleteProject(${project.id})">Delete</button>
                    </td>
                `;
                projectList.appendChild(tr);
            });
        } catch (error) {
            console.error('Error fetching projects:', error);
        }
    };

    projectForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const id = projectIdInput.value;
        const project = {
            name: document.getElementById('name').value,
            description: document.getElementById('description').value,
            status: document.getElementById('status').value,
            responsiblePerson: document.getElementById('responsible').value,
        };

        const method = id ? 'PUT' : 'POST';
        const url = id ? `${apiUrl}/${id}` : apiUrl;

        try {
            const response = await fetch(url, {
                method: method,
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(project),
            });
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
        } catch (error) {
            console.error('Error saving project:', error);
        }

        projectForm.reset();
        projectIdInput.value = '';
        cancelEditButton.style.display = 'none';
        getProjects();
    });

    cancelEditButton.addEventListener('click', () => {
        projectForm.reset();
        projectIdInput.value = '';
        cancelEditButton.style.display = 'none';
    });

    window.editProject = (id, name, description, status, responsible) => {
        projectIdInput.value = id;
        document.getElementById('name').value = name;
        document.getElementById('description').value = description;
        document.getElementById('status').value = status;
        document.getElementById('responsible').value = responsible;
        cancelEditButton.style.display = 'inline-block';
    };

    window.deleteProject = async (id) => {
        if (confirm('Are you sure you want to delete this project?')) {
            try {
                const response = await fetch(`${apiUrl}/${id}`, { method: 'DELETE' });
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }
                getProjects();
            } catch (error) {
                console.error('Error deleting project:', error);
            }
        }
    };

    getProjects();
});