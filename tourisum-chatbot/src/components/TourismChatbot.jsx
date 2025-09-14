import React, { useState } from "react";

const TourismChatbot = () => {
  const [message, setMessage] = useState("");
  const [messages, setMessages] = useState([
    {
      sender: "bot",
      text: "Hello! 👋 How can I assist you with your travel plans today?",
    },
  ]);

  const handleSend = async () => {
    if (message.trim()) {
      // Add user message to chat
      const newMessages = [...messages, { sender: "user", text: message }];
      setMessages(newMessages);

      try {
        // ✅ Call Spring Boot API
        const res = await fetch(
          `http://localhost:8080/api/v1/chat/tourisumbot?inputText=${encodeURIComponent(
            message
          )}`
        );
        const data = await res.json();

        // Add bot response to chat
        setMessages([
          ...newMessages,
          { sender: "bot", text: data.content || "No response received." },
        ]);
      } catch (error) {
        console.error("Error:", error);
        setMessages([
          ...newMessages,
          { sender: "bot", text: "⚠️ Error connecting to server." },
        ]);
      }

      setMessage(""); // clear input
    }
  };

  return (
    <div className="w-100 h-160 rounded-lg shadow-lg border border-gray-300 flex flex-col">
      {/* Header */}
      <div className="bg-blue-700 text-white flex items-center p-4 rounded-t-lg">
        <div className="bg-blue-600 rounded-full p-2 mr-3">
          <span className="text-white text-lg">🤖</span>
        </div>
        <h2 className="text-lg font-semibold flex-1">Tourism Chatbot</h2>
        <button className="text-white hover:text-gray-300">&minus;</button>
      </div>

      {/* Messages section */}
      <div className="p-4 space-y-4 flex-grow overflow-auto bg-white">
        {messages.map((msg, i) => (
          <div
            key={i}
            className={`flex items-start space-x-3 ${
              msg.sender === "user" ? "justify-end" : "justify-start"
            }`}
          >
            {msg.sender === "bot" && (
              <div className="bg-blue-600 rounded-full p-2">
                <span className="text-white text-lg">🤖</span>
              </div>
            )}
            <div
              className={`rounded-lg p-3 max-w-xs ${
                msg.sender === "user"
                  ? "bg-blue-600 text-white"
                  : "bg-gray-100 text-gray-700"
              }`}
            >
              <p>{msg.text}</p>
            </div>
          </div>
        ))}
      </div>

      {/* Input box */}
      <div className="border-t border-gray-300 p-3 flex items-center space-x-3 bg-white rounded-b-lg">
        <input
          type="text"
          placeholder="Type a message..."
          className="flex-grow border border-gray-300 rounded-full px-4 py-2 focus:outline-none focus:ring-2 focus:ring-blue-600"
          value={message}
          onChange={(e) => setMessage(e.target.value)}
          onKeyDown={(e) => {
            if (e.key === "Enter") handleSend();
          }}
        />
        <button
          onClick={handleSend}
          className="bg-blue-600 text-white px-5 py-2 rounded-lg shadow-md hover:bg-blue-700 focus:ring-2 focus:ring-blue-400 focus:outline-none transition"
        >
          Search
        </button>
      </div>
    </div>
  );
};

export default TourismChatbot;
