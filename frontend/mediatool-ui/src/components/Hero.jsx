
import { useState, useEffect } from "react";

function Hero() {

  const [url, setUrl] = useState("");
  const [message, setMessage] = useState("");
  const [mediaType, setMediaType] = useState("");
  const [embedHtml, setEmbedHtml] = useState("");
  const [loading, setLoading] = useState(false);

  // Load Instagram Embed Script
  useEffect(() => {
    if (!embedHtml) return;

    if (!document.querySelector("#instagram-embed-script")) {
      const script = document.createElement("script");
      script.id = "instagram-embed-script";
      script.src = "https://www.instagram.com/embed.js";
      script.async = true;
      document.body.appendChild(script);

      script.onload = () => {
        window.instgrm?.Embeds.process();
      };
    } else {
      window.instgrm?.Embeds.process();
    }
  }, [embedHtml]);

  const handleSubmit = async (e) => {
    e.preventDefault();

    setLoading(true);
    setMessage("");
    setMediaType("");
    setEmbedHtml("");

    try {
      // 1. Detect Instagram URL
      const response = await fetch(
        "http://localhost:8080/api/url/detect",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({ url })
        }
      );

      const data = await response.json();

      if (!response.ok || !data.valid) {
        throw new Error(data.message || "Invalid URL");
      }

      setMediaType(data.type);
      setMessage("Instagram URL detected!");

      // 2. Fetch Post / Reel Embed
      if (data.type === "POST" || data.type === "REEL") {

        const embedResponse = await fetch(
          "http://localhost:8080/api/url/embed",
          {
            method: "POST",
            headers: {
              "Content-Type": "application/json"
            },
            body: JSON.stringify({ url })
          }
        );

        const embedData = await embedResponse.json();

        if (!embedResponse.ok) {
          throw new Error(
            embedData.message || "Unable to load preview"
          );
        }

        setEmbedHtml(embedData.html);
      }

    } catch (error) {
      setMessage(error.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <section className="hero">

      <h1>Instagram Media Downloader</h1>

      <p>Paste your Instagram link below</p>

      <form onSubmit={handleSubmit}>

        <input
          type="url"
          value={url}
          onChange={(e) => setUrl(e.target.value)}
          placeholder="Paste Instagram URL here"
          required
        />

        <button type="submit" disabled={loading}>
          {loading ? "Loading..." : "Fetch Media"}
        </button>

      </form>

      {message && <p>{message}</p>}

      {mediaType && (
        <div className="result">
          <h3>Media Information</h3>
          <p>Platform: Instagram</p>
          <p>Media Type: {mediaType}</p>
        </div>
      )}

      {embedHtml && (
        <div className="instagram-preview">
          <h3>Instagram Preview</h3>

          <div
            dangerouslySetInnerHTML={{
              __html: embedHtml
            }}
          />
        </div>
      )}

      <p className="notice">
        Only use content you own or have permission to access.
      </p>

    </section>
  );
}

export default Hero;
