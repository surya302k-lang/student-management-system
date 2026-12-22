
import React, {useEffect, useState} from 'react'
import { deleteStudent, listStudents } from '../Services/StudentService'
import { useNavigate } from 'react-router-dom'

const ListStudentComponent = () => {

const [students, setStudents] = useState([])

const navigator = useNavigate();

useEffect(() => {
   getAllStudents();
},[])

function getAllStudents(){
     listStudents().then((response) => {
        setStudents(response.data);
    }).catch(error => {
        console.error(error);
    })
}

function addNewStudent(){
    navigator('/add-student')
}

function updateStudent(id){
    navigator(`/update-student/${id}`)
}

function removeStudent(id){
    console.log(id);
    deleteStudent(id).then((response) => {
            getAllStudents();
    }).catch(error => {
        console.error(error);
    })
    
   
}

  return (
    <div className='container'>
        <h2> List of Students</h2>
        <button className='btn btn-primary mb-2' onClick={addNewStudent}>Add Student</button>
        <table className='table table-striped table-bordered'>
            <thead>
                <tr>
                    <th>Student Id</th>
                    <th>FirstName</th>
                    <th>LastName</th>
                    <th>Email</th>
                    <th>Modify</th>
                </tr>
            </thead>
            <tbody>
                {
                    students.map(student => 
                        <tr key={student.id}>
                            <td>{student.id}</td>
                            <td>{student.firstName}</td>
                            <td>{student.lastName}</td>
                            <td>{student.email}</td>
                            <td>
                                <button className='btn btn-info' onClick={() => updateStudent(student.id)}>Update</button>

                                 <button className='btn btn-danger' onClick={() => removeStudent(student.id)}
                                    style ={{marginLeft: '10px'}}
                                    >Delete</button>
                            </td>
                        </tr>
                    )
                }
            </tbody>
        </table>
    </div>
  )
}

export default ListStudentComponent