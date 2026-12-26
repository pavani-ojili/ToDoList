const taskInput = document.getElementById("taskInput");
const search = document.getElementById("search");
const filter = document.getElementById("filter");
const list = document.getElementById("taskList");
let tasks = [];

// Get all tasks from Java (runs doGet)
async function loadTasks() {
  const response = await fetch("tasks");
  if (!response.ok) return alert("Could not load tasks");
  tasks = await response.json();
  showTasks();
}

// Send a change to Java (runs doPost)
async function sendTask(data) {
  const response = await fetch("tasks", { method: "POST", body: new URLSearchParams(data) });
  if (!response.ok) return alert("Could not save");
  loadTasks();
}

function showTasks() {
  list.innerHTML = "";

  tasks.forEach(function (task) {
    if (!task.name.toLowerCase().includes(search.value.toLowerCase())) return;
    if (filter.value !== "All" && task.status !== filter.value) return;

    const li = document.createElement("li");
    const span = document.createElement("span");
    span.textContent = task.name;
    li.appendChild(span);

    const isDone = task.status === "Completed";
    if (isDone) li.className = "done";

    addButton(li, isDone ? "Pending" : "Complete", function () {
      sendTask({ action: "status", id: task.id, status: isDone ? "Pending" : "Completed" });
    });
    addButton(li, "Edit", function () {
      const name = prompt("Edit task", task.name);
      if (name && name.trim()) sendTask({ action: "edit", id: task.id, name: name.trim() });
    });
    addButton(li, "Delete", function () {
      sendTask({ action: "delete", id: task.id });
    });

    list.appendChild(li);
  });

  showCounts();
}

function addButton(li, text, action) {
  const button = document.createElement("button");
  button.textContent = text;
  button.onclick = action;
  li.appendChild(button);
}

function showCounts() {
  const done = tasks.filter(t => t.status === "Completed").length;
  document.getElementById("total").textContent = tasks.length;
  document.getElementById("completed").textContent = done;
  document.getElementById("pending").textContent = tasks.length - done;
  document.getElementById("progress").value = tasks.length ? done / tasks.length : 0;
}

document.getElementById("addForm").onsubmit = function (event) {
  event.preventDefault();
  const name = taskInput.value.trim();
  if (name === "") return;
  sendTask({ action: "add", name: name });
  taskInput.value = "";
};

search.oninput = showTasks;
filter.onchange = showTasks;
loadTasks();