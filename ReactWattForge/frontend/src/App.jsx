import { useState } from 'react';

function App() {
  const [ftp, setFtp] = useState(280);
  const [type, setType] = useState('VO2MAX');
  const [duration, setDuration] = useState(3600);

  const [workout, setWorkout] = useState(null);

  function getColor(percentageFTP) {
    const percent = percentageFTP * 100;
    if (percent < 55) return '#808080'; // Gris
    if (percent < 75) return '#4CAF50'; // Vert
    if (percent < 90) return '#2196F3'; // Bleu
    if (percent < 105) return '#FFC107'; // Jaune
    if (percent < 120) return '#FF9800'; // Orange
    return '#F44336'; // Rouge
  }
  return (
    <div>
      <h1>Watt Forge</h1>

      <div>
        <label>FTP </label>
        <input 
          type="number" 
          value={ftp}
          onChange={(e) => setFtp(Number(e.target.value))}
        />
      </div>

      <div>
        <label>Type </label>
        <select
          value={type}
          onChange={(e) => setType(e.target.value)}
        >
          <option>VO2MAX</option>
          <option>ENDURANCE</option>
          <option>SEUIL</option>
          <option>FORCE</option>
          <option>TEST_FTP</option>
        </select>
      </div>

      <div>
        <label>Duration </label>
        <input 
          type="number" 
          value={duration}
          onChange={(e) => setDuration(Number(e.target.value))}
        />
      </div>

      <button
        onClick={async () => {
          const response = await fetch(`http://localhost:8080/workout?type=${type}&duration=${duration}`); 
          const data = await response.json();
          console.log(data);
          setWorkout(data);
        }}
      >
        Générer
      </button>
        <button
          onClick={() => {
            window.open(`http://localhost:8080/workout/zwo?type=${type}&duration=${duration}`,"_blank");
          }}
        >
        Télécharger ZWO
      </button>
      {/* {workout && (
        <div>
          <h2>{workout.name}</h2>
          {workout.intervals.map((interval, index) => (
            <p key={index}>
              {interval.duration/60} min @{" "}
              {Math.round(interval.percentageFTP * 100)}%
              ({Math.round(interval.percentageFTP * ftp)} W)
            </p>
          ))}
        </div>
      )} */}
      {workout && (
        <div>
          <h2>{workout.name}</h2>
          <div
            style={{
              display: 'flex',
              alignItems: 'flex-end',
              gap: '2px',
              height: '200px',
              marginTop: '20px'
            }}
          >
            {workout.intervals.map((interval, index) => (
              <div 
                key={index}
                title={`${Math.round(interval.percentageFTP * 100)}%`}
                style={{
                  width: `${interval.duration / 10}px`,
                  height: `${interval.percentageFTP * 120}px`,
                  backgroundColor: getColor(interval.percentageFTP)
                }}
              />
            ))}
          </div>
          {workout.intervals.map((interval, index) => (
            <div key={index}
                style={{ 
                  border: '1px solid #ddd',
                  borderRadius: '10px',
                  padding: '12px',
                  marginBottom: '10px',
                }} 
            >
              <h3>{interval.label}</h3>
              <p>
                {interval.duration/60} min •{" "}
                {Math.round(interval.percentageFTP * 100)}% FTP •{" "}
                {Math.round(interval.percentageFTP * ftp)} W
              </p>
              <div
                style={{
                  width: `${Math.round(interval.percentageFTP * 80)}%`,
                  height: '12px',
                  backgroundColor: getColor(interval.percentageFTP),
                  borderRadius: '6px',
                  marginBottom: '8px',
                }}
              />
              <div 
                style={{
                  borderLeft: `6px solid ${getColor(interval.percentageFTP)}`,
                  borderRadius: '10px',
                  padding: '12px',
                  marginBottom: '10px',
                }}
              >
                <p>{interval.description}</p>
              </div>
            </div>
            
          ))}
        </div>
      )}
    </div>
  );
}
export default App;