
import Navbar from "../components/Navbar";
import Hero from "../components/Hero";
import ToolCard from "../components/ToolCard";
import Footer from "../components/Footer";

function Home() {
  return (
    <>
      <Navbar />

      <Hero />

      <section id="tools" className="tools">

        <ToolCard
          icon="🔗"
          title="URL Checker"
          description="Check whether your media URL is valid."
        />

        <ToolCard
          icon="📁"
          title="Media Information"
          description="View information from permitted media sources."
        />

        <ToolCard
          icon="🗂️"
          title="Media Manager"
          description="Manage your authorized media files."
        />

      </section>

      <Footer />
    </>
  );
}

export default Home;
