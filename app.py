import streamlit as st
import sqlite3

# Database connection
conn = sqlite3.connect("students.db", check_same_thread=False)
cursor = conn.cursor()

# Create table
cursor.execute("""
CREATE TABLE IF NOT EXISTS students (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT,
    age INTEGER,
    course TEXT,
    email TEXT
)
""")
conn.commit()

st.title("🎓 Student Record Management System")
st.write("Manage Student Records using CRUD Operations")

# Sidebar menu
menu = st.sidebar.selectbox(
    "Select Operation",
    ["Add Student", "View Students", "Update Student", "Delete Student"]
)

# CREATE
if menu == "Add Student":
    st.header("Add New Student")

    name = st.text_input("Student Name")
    age = st.number_input("Age", min_value=1, max_value=100, step=1)
    course = st.text_input("Course")
    email = st.text_input("Email")

    if st.button("Add Student"):
        if name and course and email:
            cursor.execute(
                "INSERT INTO students (name, age, course, email) VALUES (?, ?, ?, ?)",
                (name, age, course, email)
            )
            conn.commit()
            st.success("Student added successfully!")
        else:
            st.warning("Please fill all fields.")

# READ
elif menu == "View Students":
    st.header("All Student Records")

    cursor.execute("SELECT * FROM students")
    data = cursor.fetchall()

    if data:
        st.table(data)
    else:
        st.info("No student records found.")

# UPDATE
elif menu == "Update Student":
    st.header("Update Student Details")

    cursor.execute("SELECT * FROM students")
    data = cursor.fetchall()

    if data:
        student_ids = [row[0] for row in data]

        student_id = st.selectbox("Select Student ID", student_ids)

        cursor.execute(
            "SELECT * FROM students WHERE id = ?", (student_id,)
        )
        student = cursor.fetchone()

        name = st.text_input("Name", student[1])
        age = st.number_input("Age", min_value=1, max_value=100,
                              value=student[2])
        course = st.text_input("Course", student[3])
        email = st.text_input("Email", student[4])

        if st.button("Update Student"):
            cursor.execute("""
                UPDATE students
                SET name=?, age=?, course=?, email=?
                WHERE id=?
            """, (name, age, course, email, student_id))

            conn.commit()
            st.success("Student updated successfully!")
    else:
        st.info("No student records available.")

# DELETE
elif menu == "Delete Student":
    st.header("Delete Student Record")

    cursor.execute("SELECT * FROM students")
    data = cursor.fetchall()

    if data:
        student_ids = [row[0] for row in data]

        student_id = st.selectbox("Select Student ID", student_ids)

        if st.button("Delete Student"):
            cursor.execute(
                "DELETE FROM students WHERE id = ?", (student_id,)
            )
            conn.commit()
            st.success("Student deleted successfully!")
    else:
        st.info("No student records available.")

conn.close()

