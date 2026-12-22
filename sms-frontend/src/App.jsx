
import './App.css'
import FooterComponent from './component/FooterComponent'
import HeaderComponent from './component/HeaderComponent'
import ListStudentComponent from './component/ListStudentComponent'
import { BrowserRouter, Route, Routes } from 'react-router-dom'
import StudentComponent from './component/StudentComponent'

function App() {
 

  return (
    <>
    <BrowserRouter>
    <HeaderComponent/>
    <Routes>
      {/* // http://localhost:2000 */}
      <Route path='/' element = {<ListStudentComponent />}></Route>
    
      {/* // http://localhost:2000/students */}
      <Route path='/students' element = {<ListStudentComponent />}></Route>

      {/* // http://localhost:2000/add-students */}
      <Route path='/add-student' element = {<StudentComponent />}></Route>

      {/* // http://localhost:2000/update-students/1 */}
      <Route path='/update-student/:id' element = {<StudentComponent />}></Route>


    </Routes>
    <FooterComponent/>
    
    </BrowserRouter>
    
    </>
  )
}

export default App
