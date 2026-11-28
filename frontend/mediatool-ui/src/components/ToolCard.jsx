
function ToolCard(props) {
  return (
    <div className="tool-card">

      <div className="tool-icon">
        {props.icon}
      </div>

      <h3>{props.title}</h3>

      <p>{props.description}</p>

      <button>
        Explore Tool
      </button>

    </div>
  );
}

export default ToolCard;
