/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

// Fetches the layout config from the backend and builds the home page.
// No section here is hardcoded - everything comes from the /layout servlet.
fetch('layout')
  .then(res => res.text())
  .then(text => {
    const lines = text.trim().split("\n");
    const direction = lines[0].split("\t")[1];
    const sections = lines.slice(1).map(line => {
      const [section, bgColor, content] = line.split("\t");
      return { section, bgColor, content: content.replace(/\\n/g, "<br>") };
    });

    const container = document.getElementById('page-container');
    container.innerHTML = "";
    container.className = "page-container";
    container.style.flexDirection = direction === 'vertical' ? 'row' : 'column';

    sections.forEach(s => {
      const div = document.createElement('div');
      div.className = 'section ' + s.section;
      div.style.backgroundColor = s.bgColor;
      div.innerHTML = s.content;
      container.appendChild(div);
    });
  })
  .catch(err => {
    document.getElementById('page-container').innerHTML = "<p>Could not load layout.</p>";
  });