import { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

function Register() {

  const navigate = useNavigate();

  const [username,setUsername] = useState("");
  const [password,setPassword] = useState("");

  const register = async () => {

    const res = await axios.post("http://localhost:8081/register",{
      username,
      password
    });

    alert(res.data);
    navigate("/");
  }

  return (
    <div>
      <h2>Register</h2>

      <input
        placeholder="Username"
        onChange={(e)=>setUsername(e.target.value)}
      />

      <br/><br/>

      <input
        type="password"
        placeholder="Password"
        onChange={(e)=>setPassword(e.target.value)}
      />

      <br/><br/>

      <button onClick={register}>Register</button>
    </div>
  );
}

export default Register;