import { useEffect, useRef, useState } from "react";

function Chat() {

  const [messages, setMessages] = useState([]);
  const [input, setInput] = useState("");
  const ws = useRef(null);

  const username = localStorage.getItem("username") || "User";

  useEffect(() => {

    ws.current = new WebSocket("ws://localhost:8081/chat");

    ws.current.onopen = () => {
      console.log("✅ Connected");
    };

    ws.current.onerror = () => {
      console.log("❌ Error");
    };

ws.current.onmessage = (event) => {

  const data = JSON.parse(event.data);

  setMessages((prev) => [
    ...prev,
    {
      sender: data.sender,
      text: data.text
    }
  ]);

};

    return () => ws.current.close();

  }, []);
const sendMessage = () => {

  if (!ws.current || ws.current.readyState !== 1) return;

  const msg = {
    sender: username,
    text: input
  };

  ws.current.send(JSON.stringify(msg));

  setInput("");
};
  return (

    <div className="wa-container">

      <div className="wa-header">
        💬 Chat App
      </div>

      <div className="wa-body">

{messages.map((msg, i) => {

  const isMe = msg.sender === username;

  return (
    <div
      key={i}
      className={`wa-msg ${isMe ? "me" : "other"}`}
    >
      {msg.text}
    </div>
  );

})}

      </div>

      <div className="wa-input">

        <input
          value={input}
          onChange={(e) => setInput(e.target.value)}
          placeholder="Type message..."
        />

        <button onClick={sendMessage}>➤</button>

      </div>

    </div>

  );
}

export default Chat;