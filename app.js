console.log("Frontend działa!");

async function loadTasks() {
    const response = await fetch("/tasks");
    const tasks = await response.json();

    const list = document.getElementById("task-list");
list.innerHTML = "";

tasks.forEach(task => {
    const li = document.createElement("li");
    li.textContent = `${task.id}. ${task.title} - ${task.status}`;
    list.appendChild(li);
const button = document.createElement("button");
    button.textContent = "usuń";
    button.addEventListener("click", async () => {
        const response = await fetch("/tasks/" + task.id, {
            method: "DELETE"
        });

        if (response.ok) {
            await loadTasks();
        }
    });
    const toggleBtn = document.createElement("button");
    toggleBtn.textContent = "Zrobione";

    toggleBtn.addEventListener("click", async () => {
        const newStatus = task.status === "TODO" ? "DONE" : "TODO";

        const updatedTask = {
            ...task,
            status: newStatus
        };

        const response = await fetch("/tasks/" + task.id, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(updatedTask)
        });

        if (response.ok) {
            await loadTasks();
        }
    });

    li.appendChild(toggleBtn);

    li.appendChild(button);
}
loadTasks();
const form = document.getElementById("form");
console.log(form);
form.addEventListener("submit", async (event) => {
    event.preventDefault();
    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;
    const task = {title, description, status: "TODO"}
    const response= await fetch("/tasks",
        {method: "POST",
    headers: {
            "Content-Type": "application/json"},
    body: JSON.stringify(task)
        });
if (response.ok) {
    await loadTasks();
    form.reset();}
else console.log("Błąd POST", response.status)
    console.log("submit działa")} );
