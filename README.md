
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Portfolio | Intermediate Programming</title>

    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        html {
            scroll-behavior: smooth;
        }

        body {
            font-family: 'Inter', sans-serif;
            background: #0d1117;
            color: #e6edf3;
            line-height: 1.7;
        }

        a {
            text-decoration: none;
            color: inherit;
        }

        .container {
            width: 90%;
            max-width: 1050px;
            margin: auto;
        }

        /* Navigation */
        nav {
            border-bottom: 1px solid #30363d;
            padding: 20px 0;
            background: #0d1117;
        }

        nav .container {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        .logo {
            font-size: 19px;
            font-weight: 800;
            color: #d2a8ff;
        }

        nav ul {
            display: flex;
            list-style: none;
            gap: 25px;
        }

        nav ul a {
            color: #8b949e;
            font-size: 13px;
            transition: .3s;
        }

        nav ul a:hover {
            color: #d2a8ff;
        }

        /* Hero */
        .hero {
            padding: 100px 0 80px;
            border-bottom: 1px solid #30363d;
        }

        .tag {
            display: inline-block;
            padding: 6px 14px;
            border: 1px solid #8957e5;
            border-radius: 30px;
            color: #d2a8ff;
            font-size: 12px;
            margin-bottom: 25px;
        }

        .hero h1 {
            font-size: clamp(38px, 7vw, 65px);
            line-height: 1.15;
            font-weight: 800;
            margin-bottom: 20px;
        }

        .hero h1 span {
            color: #d2a8ff;
        }

        .hero p {
            max-width: 650px;
            color: #8b949e;
            font-size: 16px;
            margin-bottom: 30px;
        }

        .hero-buttons {
            display: flex;
            gap: 12px;
            flex-wrap: wrap;
        }

        .btn {
            padding: 11px 22px;
            border-radius: 8px;
            font-size: 13px;
            font-weight: 600;
            transition: .3s;
        }

        .primary {
            background: #8957e5;
            color: white;
        }

        .primary:hover {
            background: #a371f7;
            transform: translateY(-3px);
        }

        .secondary {
            border: 1px solid #484f58;
            color: #e6edf3;
        }

        .secondary:hover {
            border-color: #d2a8ff;
            color: #d2a8ff;
        }

        /* Sections */
        section {
            padding: 65px 0;
            border-bottom: 1px solid #30363d;
        }

        .section-label {
            color: #a371f7;
            font-size: 12px;
            font-weight: 700;
            text-transform: uppercase;
            letter-spacing: 2px;
            margin-bottom: 10px;
        }

        .section-title {
            font-size: 29px;
            margin-bottom: 25px;
        }

        .description {
            color: #8b949e;
            max-width: 750px;
        }

        /* Cards */
        .grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(230px, 1fr));
            gap: 18px;
            margin-top: 25px;
        }

        .card {
            background: #161b22;
            border: 1px solid #30363d;
            border-radius: 12px;
            padding: 24px;
            transition: .3s;
        }

        .card:hover {
            border-color: #8957e5;
            transform: translateY(-5px);
        }

        .card .icon {
            font-size: 25px;
            margin-bottom: 15px;
        }

        .card h3 {
            font-size: 16px;
            margin-bottom: 9px;
        }

        .card p {
            color: #8b949e;
            font-size: 13px;
        }

        /* Education */
        .education-card {
            border-left: 3px solid #a371f7;
            padding: 5px 0 5px 22px;
            margin-bottom: 25px;
        }

        .education-card h3 {
            font-size: 16px;
        }

        .education-card p {
            color: #8b949e;
            font-size: 14px;
        }

        .year {
            color: #d2a8ff;
            font-size: 12px;
            font-weight: 600;
        }

        /* Projects */
        .project-card {
            display: flex;
            flex-direction: column;
            gap: 14px;
        }

        .project-number {
            color: #a371f7;
            font-size: 12px;
            font-weight: 700;
        }

        .project-card h3 {
            font-size: 17px;
        }

        .project-card p {
            flex-grow: 1;
        }

        .project-link {
            display: inline-block;
            color: #d2a8ff;
            font-size: 13px;
            font-weight: 600;
        }

        .project-link:hover {
            color: white;
        }

        .tech {
            display: inline-block;
            background: #21262d;
            color: #d2a8ff;
            border-radius: 5px;
            padding: 4px 9px;
            font-size: 11px;
            margin-top: 8px;
        }

        /* Footer */
        footer {
            text-align: center;
            padding: 35px 0;
            color: #8b949e;
            font-size: 12px;
        }

        footer span {
            color: #d2a8ff;
        }

        @media (max-width: 600px) {
            nav .container {
                flex-direction: column;
            }

            nav ul {
                gap: 14px;
                flex-wrap: wrap;
                justify-content: center;
            }

            .hero {
                padding: 70px 0;
            }

            section {
                padding: 50px 0;
            }
        }
    </style>
</head>

<body>

    <!-- Navigation -->
    <nav>
        <div class="container">
            <a href="#" class="logo">MyPortfolio.</a>

            <ul>
                <li><a href="#about">About</a></li>
                <li><a href="#education">Education</a></li>
                <li><a href="#interests">Interests</a></li>
                <li><a href="#projects">Projects</a></li>
            </ul>
        </div>
    </nav>

    <!-- Hero Section -->
    <header class="hero">
        <div class="container">
            <div class="tag">✦ LEE ANDREI B. MALLARI</div>

            <h1>Hello, everyone!<br>
                I'm an aspiring <span>IT Professional.</span>
            </h1>

            <p>
                Welcome to my programming portfolio! This space showcases
                my laboratory exercises, projects, and learning journey
                in organizing, managing, and handling data through
                programming.
            </p>

            <div class="hero-buttons">
                <a href="#projects" class="btn primary">Explore My Projects ↗</a>
                <a href="#about" class="btn secondary">Get to Know Me</a>
            </div>
        </div>
    </header>

    <main class="container">

        <!-- About Me -->
        <section id="about">
            <div class="section-label">01 / Introduction</div>
            <h2 class="section-title">About Me</h2>

            <p class="description">
                I am a positive person who enjoys spending quality time
                with family and friends while also appreciating my
                personal space. I love listening to music while coding,
                discovering new ideas, and continuously improving my
                programming skills.
            </p>

            <div class="grid">
                <div class="card">
                    <div class="icon">💻</div>
                    <h3>Passionate Learner</h3>
                    <p>Always curious about technology and eager to learn new programming concepts.</p>
                </div>

                <div class="card">
                    <div class="icon">🎧</div>
                    <h3>Music Lover</h3>
                    <p>Music keeps me inspired, focused, and motivated while working.</p>
                </div>

                <div class="card">
                    <div class="icon">🌱</div>
                    <h3>Growth Mindset</h3>
                    <p>Believing that every experience is an opportunity to improve.</p>
                </div>
            </div>
        </section>

        <!-- Beliefs -->
        <section>
            <div class="section-label">02 / Personal Values</div>
            <h2 class="section-title">What I Believe In</h2>

            <div class="grid">
                <div class="card">
                    <div class="icon">🤝</div>
                    <h3>Everything Goes Back to You.</h3>
                    <p>Always choose kindness because your actions matter.</p>
                </div>

                <div class="card">
                    <div class="icon">💪</div>
                    <h3>Believe in Yourself.</h3>
                    <p>Trust your abilities and never stop believing in your potential.</p>
                </div>

                <div class="card">
                    <div class="icon">🙏</div>
                    <h3>Everything Happens for a Reason.</h3>
                    <p>Embrace every experience and learn from every chapter of life.</p>
                </div>
            </div>
        </section>

        <!-- Education -->
        <section id="education">
            <div class="section-label">03 / Academic Background</div>
            <h2 class="section-title">Education</h2>

            <div class="education-card">
                <div class="year">COLLEGE</div>
                <h3>National University – Clark</h3>
                <p>Bachelor of Science in Information Technology</p>
                <p>Specialization in Mobile and Web Application (BSIT-MNL)</p>
            </div>

            <div class="education-card">
                <div class="year">SENIOR HIGH SCHOOL</div>
                <h3>Angeles City Science High School</h3>
                <p>Science, Technology, Engineering, and Mathematics (STEM)</p>
            </div>
        </section>

        <!-- Interests -->
        <section id="interests">
            <div class="section-label">04 / Beyond Programming</div>
            <h2 class="section-title">Things I Love</h2>

            <div class="grid">
                <div class="card">
                    <div class="icon">🍵</div>
                    <h3>Matcha</h3>
                    <p>My favorite fuel for productivity.</p>
                </div>

                <div class="card">
                    <div class="icon">🎶</div>
                    <h3>Music</h3>
                    <p>My perfect companion while coding and working.</p>
                </div>

                <div class="card">
                    <div class="icon">🌙</div>
                    <h3>Late Nights</h3>
                    <p>Enjoying peaceful moments when the world is silent.</p>
                </div>

                <div class="card">
                    <div class="icon">🍕</div>
                    <h3>Food & Sleep</h3>
                    <p>The ultimate combination for recharging.</p>
                </div>

                <div class="card">
                    <div class="icon">🚀</div>
                    <h3>Technology</h3>
                    <p>Exploring new technologies and building cool projects.</p>
                </div>
            </div>
        </section>

        <!-- Projects -->
        <section id="projects">
            <div class="section-label">05 / My Work</div>
            <h2 class="section-title">My Projects</h2>

            <p class="description">
                Here are some of my laboratory activities for
                Intermediate Programming. Each task represents
                my progress and understanding of Java programming.
            </p>

            <div class="grid">

                <div class="card project-card">
                    <div class="project-number">LAB TASK 01</div>
                    <h3>Two Dimensional Arrays</h3>
                    <p>
                        A laboratory exercise focused on understanding
                        and implementing two-dimensional arrays in Java.
                    </p>
                    <div>
                        <span class="tech">Java</span>
                        <span class="tech">Arrays</span>
                    </div>
                    <a href="./TwoDim.java" class="project-link">View Source Code ↗</a>
                </div>

                <div class="card project-card">
                    <div class="project-number">LAB TASK 02</div>
                    <h3>Three Dimensional Arrays</h3>
                    <p>
                        An exercise exploring multidimensional arrays
                        and organizing data using three-dimensional structures.
                    </p>
                    <div>
                        <span class="tech">Java</span>
                        <span class="tech">3D Arrays</span>
                    </div>
                    <a href="./ThreeDim.java" class="project-link">View Source Code ↗</a>
                </div>

                <div class="card project-card">
                    <div class="project-number">LAB TASK 03</div>
                    <h3>Java Methods</h3>
                    <p>
                        A programming exercise demonstrating the use
                        of methods for organized and reusable code.
                    </p>
                    <div>
                        <span class="tech">Java</span>
                        <span class="tech">Methods</span>
                    </div>
                    <a href="./JavaMethods.java" class="project-link">View Source Code ↗</a>
                </div>

                <div class="card project-card">
                    <div class="project-number">Midterm Task 1</div>
                    <h3>Two Dimensional Arrays</h3>
                    <p>
                        Two Dimensional Array Documentation.

                    </p>
                    <div>
                        <span class="tech">Java</span>
                        <span class="tech">Arrays</span>
                    </div>
                    <a href="task1.pdf.pdf" class="project-link">View Source Code ↗</a>
                </div>

                <div class="card project-card">
                    <div class="project-number">Midterm Task 2</div>
                    <h3>Three Dimensional Arrays</h3>
                    <p>
                        Three Dimensional Array Documentation.
                        
                    </p>
                    <div>
                        <span class="tech">Java</span>
                        <span class="tech">3D Arrays</span>
                    </div>
                    <a href="task2.pdf.pdf" class="project-link">View Source Code ↗</a>
                </div>

                <div class="card project-card">
                    <div class="project-number">Midterm Task 3</div>
                    <h3>Java Methods</h3>
                    <p>
                        Methods Documentation.
                        
                    </p>
                    <div>
                        <span class="tech">Java</span>
                        <span class="tech">Methods</span>
                    </div>
                    <a href="task3.pdf.pdf" class="project-link">View Source Code ↗</a>
                </div><div class="card project-card">
                    <div class="project-number">LAB TASK 01</div>
                    <h3>Two Dimensional Arrays</h3>
                    <p>
                        A laboratory exercise focused on understanding
                        and implementing two-dimensional arrays in Java.
                    </p>
                    <div>
                        <span class="tech">Java</span>
                        <span class="tech">Arrays</span>
                    </div>
           
                        
                </div>

            </div>
        </section>

    </main>

    <!-- Footer -->
    <footer>
        <p>Designed & Built with <span>♥</span> by Me</p>
        <p>© 2026 My Intermediate Programming Portfolio</p>
    </footer>

</body>
</html>
