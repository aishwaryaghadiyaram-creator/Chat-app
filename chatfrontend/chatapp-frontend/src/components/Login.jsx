import { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

function Login() {

  const navigate = useNavigate();

  const [username,setUsername] = useState("");
  const [password,setPassword] = useState("");

  const login = async () => {

    try{

      const res = await axios.post("http://localhost:8081/login",{
        username,
        password
      });

      console.log(res.data);

      if(res.data === "Login Success"){
        localStorage.setItem("username",username);
        navigate("/chat");
      }else{
        alert("Invalid Login");
      }

    }catch(err){
      console.log(err);
      alert("Server error");
    }
  }

  return (
    <div>

      <h2>Login</h2>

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

      <button onClick={login}>Login</button>

    </div>
  );
}

export default Login;