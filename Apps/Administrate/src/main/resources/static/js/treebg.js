(() => {
    const canvas = document.getElementById("tree-background");

    if (!canvas) {
        return;
    }

    const context = canvas.getContext("2d");
    const reducedMotion = window.matchMedia(
        "(prefers-reduced-motion: reduce)"
    ).matches;

    let width;
    let height;
    let pixelRatio;
    let particles = [];
    let treePoints = [];
    let animationFrame;

    const configuration = {
        particleColour: "#b7d98c",
        fallingParticleColour: "#8ead72",
        treeColour: "#c5df9d",
        backgroundOpacity: 0.8,
        maxParticles: 850
    };

    function resizeCanvas() {
        pixelRatio = Math.min(window.devicePixelRatio || 1, 2);

        width = window.innerWidth;
        height = window.innerHeight;

        canvas.width = width * pixelRatio;
        canvas.height = height * pixelRatio;

        canvas.style.width = `${width}px`;
        canvas.style.height = `${height}px`;

        context.setTransform(pixelRatio, 0, 0, pixelRatio, 0, 0);

        createParticles();
        createTree();
    }

    function createParticles() {
        const amount = Math.min(
            configuration.maxParticles,
            Math.floor((width * height) / 1800)
        );

        particles = Array.from({ length: amount }, () => ({
            x: Math.random() * width,
            y: Math.random() * height,
            speed: Math.random() * 0.35 + 0.08,
            drift: Math.random() * 0.5 - 0.25,
            size: Math.random() * 1.6 + 0.5,
            opacity: Math.random() * 0.55 + 0.08,
            character: Math.random() > 0.5 ? "." : "·"
        }));
    }

    function addLine(points, x1, y1, x2, y2, density = 18) {
        const distance = Math.hypot(x2 - x1, y2 - y1);
        const amount = Math.max(2, Math.floor(distance / density));

        for (let index = 0; index <= amount; index++) {
            const progress = index / amount;

            points.push({
                x: x1 + (x2 - x1) * progress,
                y: y1 + (y2 - y1) * progress,
                size: Math.random() * 1.6 + 0.7,
                opacity: Math.random() * 0.5 + 0.35
            });
        }
    }

    function createTree() {
        treePoints = [];

        const treeX = width * 0.76;
        const groundY = height * 0.86;
        const treeTop = height * 0.18;

        // Main trunk
        addLine(
            treePoints,
            treeX,
            groundY,
            treeX - width * 0.015,
            height * 0.53,
            10
        );

        addLine(
            treePoints,
            treeX - width * 0.015,
            height * 0.53,
            treeX + width * 0.015,
            treeTop,
            10
        );

        // Main branches
        const branches = [
            [treeX, height * 0.58, treeX - width * 0.20, height * 0.33],
            [treeX, height * 0.55, treeX + width * 0.20, height * 0.31],
            [treeX, height * 0.47, treeX - width * 0.12, height * 0.22],
            [treeX, height * 0.45, treeX + width * 0.13, height * 0.20],
            [treeX - width * 0.07, height * 0.40, treeX - width * 0.28, height * 0.27],
            [treeX + width * 0.07, height * 0.38, treeX + width * 0.29, height * 0.26]
        ];

        for (const branch of branches) {
            addLine(treePoints, ...branch, 13);
        }

        // Leaf clusters
        const clusters = [
            [treeX - width * 0.22, height * 0.32, width * 0.12],
            [treeX + width * 0.21, height * 0.30, width * 0.13],
            [treeX - width * 0.13, height * 0.22, width * 0.11],
            [treeX + width * 0.15, height * 0.20, width * 0.12],
            [treeX, height * 0.16, width * 0.14]
        ];

        for (const [centerX, centerY, radius] of clusters) {
            for (let index = 0; index < 180; index++) {
                const angle = Math.random() * Math.PI * 2;
                const distance = Math.sqrt(Math.random()) * radius;

                treePoints.push({
                    x: centerX + Math.cos(angle) * distance,
                    y: centerY + Math.sin(angle) * distance * 0.7,
                    size: Math.random() * 1.8 + 0.6,
                    opacity: Math.random() * 0.65 + 0.15
                });
            }
        }
    }

    function drawTree(time) {
        context.fillStyle = configuration.treeColour;
        context.textAlign = "center";
        context.textBaseline = "middle";

        for (const point of treePoints) {
            const movement = Math.sin(time * 0.0015 + point.y * 0.02) * 1.2;

            context.globalAlpha = point.opacity;
            context.font = `${point.size * 5}px monospace`;

            context.fillText(
                Math.random() > 0.5 ? "." : "·",
                point.x + movement,
                point.y
            );
        }
    }

    function drawFallingParticles(time) {
        context.fillStyle = configuration.fallingParticleColour;
        context.textAlign = "center";
        context.textBaseline = "middle";

        for (const particle of particles) {
            if (!reducedMotion) {
                particle.y += particle.speed;
                particle.x +=
                    particle.drift +
                    Math.sin(time * 0.001 + particle.y) * 0.05;
            }

            if (particle.y > height + 10) {
                particle.y = -10;
                particle.x = Math.random() * width;
            }

            context.globalAlpha = particle.opacity;
            context.font = `${particle.size * 5}px monospace`;

            context.fillText(
                particle.character,
                particle.x,
                particle.y
            );
        }
    }

    function drawGlow() {
        const gradient = context.createRadialGradient(
            width * 0.76,
            height * 0.36,
            0,
            width * 0.76,
            height * 0.36,
            width * 0.42
        );

        gradient.addColorStop(0, "rgba(183, 217, 140, 0.12)");
        gradient.addColorStop(1, "rgba(183, 217, 140, 0)");

        context.globalAlpha = 1;
        context.fillStyle = gradient;
        context.fillRect(0, 0, width, height);
    }

    function animate(time) {
        context.clearRect(0, 0, width, height);

        drawGlow();
        drawTree(time);
        drawFallingParticles(time);

        context.globalAlpha = 1;

        if (!reducedMotion) {
            animationFrame = requestAnimationFrame(animate);
        }
    }

    window.addEventListener("resize", resizeCanvas);

    resizeCanvas();
    animate(0);

    window.addEventListener("beforeunload", () => {
        cancelAnimationFrame(animationFrame);
    });
})();