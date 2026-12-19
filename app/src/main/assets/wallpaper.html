<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
<title>OnePlus 15 Hyper-Neon Beat</title>
<style>
  * { margin: 0; padding: 0; box-sizing: border-box; user-select: none; }
  html, body {
    width: 100%; height: 100%;
    overflow: hidden;
    background: #000000;
    touch-action: none;
  }
  canvas { display: block; width: 100%; height: 100%; }
</style>
</head>
<body>
<canvas id="gl"></canvas>

<script id="vs" type="x-shader/x-vertex">
  attribute vec2 pos;
  void main() {
    gl_Position = vec4(pos, 0.0, 1.0);
  }
</script>

<script id="fs" type="x-shader/x-fragment">
  precision highp float;

  uniform vec2 u_res;
  uniform float u_time;
  uniform vec2 u_touch;
  uniform float u_pulse;
  uniform float u_hold;
  uniform vec2 u_tilt;

  mat2 rot(float a) {
    float s = sin(a), c = cos(a);
    return mat2(c, -s, s, c);
  }

  vec3 neonPalette(float t) {
    vec3 a = vec3(0.5, 0.5, 0.5);
    vec3 b = vec3(0.5, 0.5, 0.5);
    vec3 c = vec3(1.0, 1.0, 1.0);
    vec3 d = vec3(0.80, 0.15, 0.45);
    return a + b * cos(6.28318 * (c * t + d));
  }

  float map(vec3 p) {
    float spinBoost = u_hold * 1.2;
    p.xz *= rot(u_time * 0.34 + spinBoost + u_tilt.x * 1.5);
    p.xy *= rot(u_time * 0.24 + spinBoost * 0.7 + u_tilt.y * 1.5);

    float activeEnergy = max(u_pulse * 1.35, u_hold * 0.35);
    float wave = sin(length(p) * 8.5 - u_time * 8.0) * activeEnergy * 0.25;
    
    vec3 q = p * 2.6 + vec3(0.0, 0.0, u_time * 0.75);
    float g1 = dot(sin(q), cos(q.yzx));
    float g2 = dot(sin(q * 2.3 - u_time * 1.1), cos(q.zxy * 2.3)) * 0.42;
    
    float sphere = length(p) - (1.18 + wave);
    float ribs = abs(g1 + g2) * 0.24 - 0.03;
    return max(sphere, ribs);
  }

  void main() {
    vec2 uv = (gl_FragCoord.xy - 0.5 * u_res.xy) / min(u_res.x, u_res.y);
    
    vec2 camOffset = (u_touch - 0.5) * 0.9 + u_tilt * 0.55;
    vec3 ro = vec3(camOffset.x, camOffset.y, -2.95 + u_pulse * 0.48);
    vec3 rd = normalize(vec3(uv - camOffset * 0.25, 1.35));

    vec3 col = vec3(0.005, 0.002, 0.015);
    vec2 touchUV = (u_touch - 0.5) * vec2(u_res.x / min(u_res.x, u_res.y), u_res.y / min(u_res.x, u_res.y));
    float bgGlow = exp(-length(uv - touchUV) * 2.8);
    col += vec3(0.05, 0.85, 1.0) * bgGlow * (0.25 + max(u_pulse, u_hold) * 0.75);

    float t = 0.0;
    for (int i = 0; i < 68; i++) {
      vec3 p = ro + rd * t;
      float d = map(p);
      
      float stepGlow = 0.014 / (0.014 + abs(d) * 1.15);
      float colorPhase = length(p) * 0.55 - u_time * 0.25 + u_pulse * 0.45;
      vec3 neonCol = neonPalette(colorPhase);
      neonCol = pow(neonCol, vec3(0.85)) * 1.45;
      
      vec3 touchBurst = mix(vec3(0.0, 1.0, 0.95), vec3(0.75, 1.0, 0.1), sin(u_time * 4.0) * 0.5 + 0.5);
      neonCol = mix(neonCol, touchBurst, clamp(u_pulse * 0.85, 0.0, 1.0));

      col += neonCol * stepGlow * 0.016;

      if (d < 0.0025 || t > 5.5) break;
      t += max(d * 0.62, 0.018);
    }

    float distToTouch = length(uv - touchUV);
    float ring1 = smoothstep(0.03, 0.0, abs(distToTouch - (1.0 - u_pulse) * 0.85)) * u_pulse;
    float ring2 = smoothstep(0.02, 0.0, abs(distToTouch - (1.0 - u_pulse) * 0.55)) * u_pulse;
    col += vec3(0.0, 1.0, 0.95) * ring1 * 1.8;
    col += vec3(1.0, 0.1, 0.85) * ring2 * 1.5;

    col = 1.0 - exp(-col * 1.5);
    col = pow(col, vec3(1.22));

    gl_FragColor = vec4(col, 1.0);
  }
  <script>
class CornerDrums {
  constructor(onVisualBeat) {
    this.ctx = null;
    this.noiseBuffer = null;
    this.holdTimer = null;
    this.loopInterval = null;
    this.step = 0;
    this.onVisualBeat = onVisualBeat;
  }

  init() {
    if (!this.ctx) {
      const AudioCtx = window.AudioContext || window.webkitAudioContext;
      this.ctx = new AudioCtx();
      const len = this.ctx.sampleRate * 0.35;
      this.noiseBuffer = this.ctx.createBuffer(1, len, this.ctx.sampleRate);
      const data = this.noiseBuffer.getChannelData(0);
      for (let i = 0; i < len; i++) data[i] = Math.random() * 2 - 1;
    }
    if (this.ctx.state === 'suspended') {
      this.ctx.resume();
    }
  }

  playKick() {
    this.init();
    const now = this.ctx.currentTime;
    const osc = this.ctx.createOscillator();
    const gain = this.ctx.createGain();

    osc.type = 'sine';
    osc.frequency.setValueAtTime(160, now);
    osc.frequency.exponentialRampToValueAtTime(46, now + 0.16);

    gain.gain.setValueAtTime(0.95, now);
    gain.gain.exponentialRampToValueAtTime(0.001, now + 0.26);

    osc.connect(gain);
    gain.connect(this.ctx.destination);
    osc.start(now);
    osc.stop(now + 0.28);
  }

  playClap() {
    this.init();
    const now = this.ctx.currentTime;

    [0, 0.014, 0.028].forEach((offset, idx) => {
      const noise = this.ctx.createBufferSource();
      noise.buffer = this.noiseBuffer;

      const filter = this.ctx.createBiquadFilter();
      filter.type = 'bandpass';
      filter.frequency.value = 1450;
      filter.Q.value = 1.4;

      const gain = this.ctx.createGain();
      const dur = idx === 2 ? 0.22 : 0.04;
      gain.gain.setValueAtTime(0.75, now + offset);
      gain.gain.exponentialRampToValueAtTime(0.001, now + offset + dur);

      noise.connect(filter);
      filter.connect(gain);
      gain.connect(this.ctx.destination);
      noise.start(now + offset);
      noise.stop(now + offset + dur + 0.01);
    });
  }

  playHat(open = false) {
    this.init();
    const now = this.ctx.currentTime;
    const noise = this.ctx.createBufferSource();
    noise.buffer = this.noiseBuffer;

    const filter = this.ctx.createBiquadFilter();
    filter.type = 'highpass';
    filter.frequency.value = 6200;

    const dur = open ? 0.22 : 0.065;
    const gain = this.ctx.createGain();
    gain.gain.setValueAtTime(0.55, now);
    gain.gain.exponentialRampToValueAtTime(0.001, now + dur);

    noise.connect(filter);
    filter.connect(gain);
    gain.connect(this.ctx.destination);
    noise.start(now);
    noise.stop(now + dur + 0.01);
  }

  playTom() {
    this.init();
    const now = this.ctx.currentTime;
    const osc = this.ctx.createOscillator();
    const gain = this.ctx.createGain();

    osc.type = 'triangle';
    osc.frequency.setValueAtTime(240, now);
    osc.frequency.exponentialRampToValueAtTime(95, now + 0.18);

    gain.gain.setValueAtTime(0.85, now);
    gain.gain.exponentialRampToValueAtTime(0.001, now + 0.22);

    osc.connect(gain);
    gain.connect(this.ctx.destination);
    osc.start(now);
    osc.stop(now + 0.24);
  }

  hitCorner(normX, normY) {
    const isRight = normX >= 0.5;
    const isTop = normY >= 0.5;

    if (!isRight && isTop) {
      this.playClap();
    } else if (isRight && isTop) {
      this.playHat(false);
    } else if (!isRight && !isTop) {
      this.playKick();
    } else {
      this.playTom();
    }
  }

  startHoldGroove() {
    this.stopHoldGroove();
    this.holdTimer = setTimeout(() => {
      this.step = 0;
      const playStep = () => {
        const s = this.step % 16;
        if (s === 0 || s === 3 || s === 6 || s === 10) {
          this.playKick();
          this.onVisualBeat(1.0);
        }
        if (s === 4 || s === 12 || s === 14) {
          this.playClap();
          this.onVisualBeat(0.95);
        }
        if (s === 2 || s === 8 || s === 15) {
          this.playHat(s === 14);
          this.onVisualBeat(0.45);
        }
        if (s === 7 || s === 11) {
          this.playTom();
          this.onVisualBeat(0.65);
        }
        this.step++;
      };

      playStep();
      this.loopInterval = setInterval(playStep, 128);
    }, 320);
  }

  stopHoldGroove() {
    if (this.holdTimer) {
      clearTimeout(this.holdTimer);
      this.holdTimer = null;
    }
    if (this.loopInterval) {
      clearInterval(this.loopInterval);
      this.loopInterval = null;
    }
  }
}

let pulse = 0.0;
const drums = new CornerDrums((strength) => {
  pulse = Math.max(pulse, strength);
});

const canvas = document.getElementById('gl');
const gl = canvas.getContext('webgl', { antialias: false, powerPreference: 'high-performance' });

function compile(type, src) {
  const s = gl.createShader(type);
  gl.shaderSource(s, src);
  gl.compileShader(s);
  return s;
}

const prog = gl.createProgram();
gl.attachShader(prog, compile(gl.VERTEX_SHADER, document.getElementById('vs').text));
gl.attachShader(prog, compile(gl.FRAGMENT_SHADER, document.getElementById('fs').text));
gl.linkProgram(prog);
gl.useProgram(prog);

const buf = gl.createBuffer();
gl.bindBuffer(gl.ARRAY_BUFFER, buf);
gl.bufferData(gl.ARRAY_BUFFER, new Float32Array([-1,-1, 1,-1, -1,1, 1,1]), gl.STATIC_DRAW);

const posLoc = gl.getAttribLocation(prog, 'pos');
gl.enableVertexAttribArray(posLoc);
gl.vertexAttribPointer(posLoc, 2, gl.FLOAT, false, 0, 0);

const uRes   = gl.getUniformLocation(prog, 'u_res');
const uTime  = gl.getUniformLocation(prog, 'u_time');
const uTouch = gl.getUniformLocation(prog, 'u_touch');
const uPulse = gl.getUniformLocation(prog, 'u_pulse');
const uHold  = gl.getUniformLocation(prog, 'u_hold');
const uTilt  = gl.getUniformLocation(prog, 'u_tilt');

let touch = { x: 0.5, y: 0.5, tx: 0.5, ty: 0.5 };
let tilt  = { x: 0.0, y: 0.0, tx: 0.0, ty: 0.0 };
let hold  = 0.0;
let isDown = false;

function resize() {
  const dpr = Math.min(window.devicePixelRatio || 1, 1.75);
  canvas.width = window.innerWidth * dpr;
  canvas.height = window.innerHeight * dpr;
  gl.viewport(0, 0, canvas.width, canvas.height);
}
window.addEventListener('resize', resize);
resize();

function handleStart(x, y) {
  isDown = true;
  touch.tx = x / window.innerWidth;
  touch.ty = 1.0 - (y / window.innerHeight);
  pulse = 1.0;
  drums.hitCorner(touch.tx, touch.ty);
  drums.startHoldGroove();
}

function handleMove(x, y) {
  if (!isDown) return;
  touch.tx = x / window.innerWidth;
  touch.ty = 1.0 - (y / window.innerHeight);
}

function handleEnd() {
  isDown = false;
  drums.stopHoldGroove();
}

window.addEventListener('touchstart', e => handleStart(e.touches[0].clientX, e.touches[0].clientY), { passive: true });
window.addEventListener('touchmove',  e => handleMove(e.touches[0].clientX, e.touches[0].clientY), { passive: true });
window.addEventListener('touchend',   handleEnd);
window.addEventListener('touchcancel', handleEnd);

window.addEventListener('mousedown',  e => handleStart(e.clientX, e.clientY));
window.addEventListener('mousemove',  e => handleMove(e.clientX, e.clientY));
window.addEventListener('mouseup',    handleEnd);

window.addEventListener('deviceorientation', e => {
  if (e.gamma !== null && e.beta !== null) {
    tilt.tx = Math.max(-1, Math.min(1, e.gamma / 35));
    tilt.ty = Math.max(-1, Math.min(1, (e.beta - 45) / 35));
  }
}, true);

let start = performance.now();
function loop(now) {
  const t = (now - start) * 0.001;

  touch.x += (touch.tx - touch.x) * 0.14;
  touch.y += (touch.ty - touch.y) * 0.14;
  tilt.x  += (tilt.tx - tilt.x) * 0.08;
  tilt.y  += (tilt.ty - tilt.y) * 0.08;
  pulse   *= 0.90;
  hold    += ((isDown ? 1.0 : 0.0) - hold) * 0.12;

  gl.uniform2f(uRes, canvas.width, canvas.height);
  gl.uniform1f(uTime, t);
  gl.uniform2f(uTouch, touch.x, touch.y);
  gl.uniform1f(uPulse, pulse);
  gl.uniform1f(uHold, hold);
  gl.uniform2f(uTilt, tilt.x, tilt.y);

  gl.drawArrays(gl.TRIANGLE_STRIP, 0, 4);
  requestAnimationFrame(loop);
}
requestAnimationFrame(loop);
</script>
</body>
</html>

</script>
