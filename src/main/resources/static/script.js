const API_URL = "http://localhost:8080/members";
let editMode = false;

document.addEventListener("DOMContentLoaded", loadMembers);

// ================= LOAD MEMBERS =================
async function loadMembers() {
    const res = await fetch(API_URL);
    const members = await res.json();

    const table = document.getElementById("memberTable");
    table.innerHTML = "";

    members.forEach(m => {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${m.id}</td>
            <td>${m.name}</td>
            <td>
                <button class="edit-btn" onclick="editMember(${m.id}, \`${m.name}\`)">Edit</button>
                <button class="delete-btn" onclick="deleteMember(${m.id})">Delete</button>
            </td>
        `;
        table.appendChild(row);
    });
}

// ================= SAVE / UPDATE =================
async function saveMember() {
    const id = document.getElementById("memberId").value;
    const name = document.getElementById("memberName").value;

    if (!id || !name) {
        alert("Please fill all fields");
        return;
    }

    // -------- EDIT MODE (NO DUPLICATE CHECK) --------
    if (editMode) {
        await fetch(`${API_URL}/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ name })
        });

        resetForm();
        await loadMembers();   // ✅ guaranteed latest data
        return;
    }

    // -------- ADD MODE (DUPLICATE CHECK) --------
    const res = await fetch(API_URL);
    const members = await res.json();

    const exists = members.some(m => m.id == id);
    if (exists) {
        alert("⚠ Member with this ID already exists!");
        return;
    }

    await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ id, name })
    });

    resetForm();
    await loadMembers();
}

// ================= EDIT =================
function editMember(id, name) {
    document.getElementById("memberId").value = id;
    document.getElementById("memberName").value = name;
    document.getElementById("memberId").disabled = true;
    editMode = true;
}

// ================= DELETE =================
async function deleteMember(id) {
    await fetch(`${API_URL}/${id}`, { method: "DELETE" });
    await loadMembers();
}

// ================= RESET =================
function resetForm() {
    document.getElementById("memberId").value = "";
    document.getElementById("memberName").value = "";
    document.getElementById("memberId").disabled = false;
    editMode = false;
}
