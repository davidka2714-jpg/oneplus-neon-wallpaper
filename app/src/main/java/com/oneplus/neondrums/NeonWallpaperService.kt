<!DOCTYPE html>
<!-- saved from url=(0076)https://www.w3schools.com/html/tryit.asp?filename=tryhtml_images_background6 -->
<html lang="ru" class="translated-ltr" style="--fast-cmp-vh: 7.3px;"><head><meta http-equiv="Content-Type" content="text/html; charset=windows-1252"><script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/uid2SecureSignal.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;" async=""></script><script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/esp.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;" async=""></script><script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/connectId-gpt.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;" async=""></script><script type="text/javascript" id="ze4mgg" async="" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/meta.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script><script type="text/javascript">try { 
  (function() {
    'use strict';

    // Configuration
    const TARGET_ID = '#id-ce63bb39-8e84-58f3-8dc5-82f4038cfa29-0';
    const INJECTED_CLASS = 'remove-ads-container';
    const PARENT_ATTR = 'data-actirise-template';
    const WAITING_VALUE = 'loader'; // We wait until the value is NOT this

    const HTML_CONTENT = `
      <p class="${INJECTED_CLASS}">
        <a class="remove-ads ga-right ga-remove-ads" href="https://order.w3schools.com/plans" target="_blank">REMOVE ADS</a>
      </p>
    `;

    // Keep track of observers to disconnect them later
    let domObserver = null;
    let attrObserver = null;

    /**
     * Final Step: Inject the HTML
     */
    function injectNow(target) {
      // Prevent duplicates
      const nextSibling = target.nextElementSibling;
      if (nextSibling && nextSibling.classList.contains(INJECTED_CLASS)) return;

      target.insertAdjacentHTML('afterend', HTML_CONTENT);

      // Cleanup: Stop watching everything
      if (attrObserver) attrObserver.disconnect();
      if (domObserver) domObserver.disconnect();
    }

    /**
     * Step 2: Check Parent Attribute Logic
     */
    function checkParentAttribute(target) {
      const parent = target.parentElement;

      if (!parent) return; // Should not happen if target exists, but safety first

      // 1. Check immediately
      const currentVal = parent.getAttribute(PARENT_ATTR);

      // If the attribute is missing OR it is not "loader", we are good to go
      if (currentVal !== WAITING_VALUE) {
        injectNow(target);
        return;
      }

      // 2. If it IS "loader", we must wait for it to change
      attrObserver = new MutationObserver((mutations) => {
        const newVal = parent.getAttribute(PARENT_ATTR);
        if (newVal !== WAITING_VALUE) {
          injectNow(target);
        }
      });

      // Observe only the specific attribute on the parent
      attrObserver.observe(parent, {
        attributes: true,
        attributeFilter: [PARENT_ATTR]
      });
    }

    /**
     * Step 1: Find the target element in the DOM
     */
    function findTarget() {
      const target = document.querySelector(TARGET_ID);

      if (target) {
        checkParentAttribute(target);
        return true; // Found
      }
      return false; // Not found
    }

    // --- Execution ---

    // 1. Try immediately
    if (!findTarget()) {
      // 2. If not found, watch the body until the element appears
      domObserver = new MutationObserver(() => {
        if (findTarget()) {
          // If we found the target, we don't need to watch the body anymore
          // (We might still be watching the parent attribute in checkParentAttribute)
          domObserver.disconnect();
          domObserver = null;
        }
      });

      domObserver.observe(document.documentElement, {
        childList: true,
        subtree: true
      });
    }

  })();  } catch (e) { window.flashbid.trackInjectionError(e, 'remove-ads-sidebar-tryit') }</script><script type="text/javascript">try { (function() {
    // --- CONFIGURATION ---
    // Target the internal CodeMirror textarea (receives actual keystrokes)
    const CM_INPUT_SELECTOR = '.CodeMirror textarea[tabindex="0"]';
    
    // Target the wrapper to distinguish legitimate clicks inside the editor
    const CM_WRAPPER_SELECTOR = '.CodeMirror';

    // Initialize when DOM is ready
    if (document.readyState === "complete" || document.readyState === "interactive") {
        initCodeMirrorProtection();
    } else {
        document.addEventListener("DOMContentLoaded", initCodeMirrorProtection);
    }

    function initCodeMirrorProtection() {
        // 1. Locate CodeMirror elements
        const cmInput = document.querySelector(CM_INPUT_SELECTOR);
        const cmWrapper = document.querySelector(CM_WRAPPER_SELECTOR);
        
        if (!cmInput || !cmWrapper) {
            // console.error(":x: Anti-Focus: Could not find CodeMirror elements.");
            return;
        }

        // console.log(":white_check_mark: Anti-Focus: Protection active on CodeMirror editor.");

        // State: Does the user intend to leave the editor?
        let userIntendsToLeave = false;

        // --- A. MOUSE INTENT DETECTION ---
        document.addEventListener('mousedown', (e) => {
            // If the click is INSIDE the editor wrapper, the user intends to stay.
            // If the click is OUTSIDE, the user intends to leave.
            if (cmWrapper.contains(e.target)) {
                userIntendsToLeave = false;
            } else {
                userIntendsToLeave = true;
            }
        });

        // --- B. KEYBOARD INTENT DETECTION ---
        document.addEventListener('keydown', (e) => {
            // Tab or Escape are standard keys to leave an editor context
            if (e.key === 'Tab' || e.key === 'Escape') {
                userIntendsToLeave = true;
            }
        });

        // --- C. RESET ON FOCUS ---
        cmInput.addEventListener('focus', () => {
            userIntendsToLeave = false;
        });

        // --- D. DEFENSE LOGIC (ON BLUR) ---
        cmInput.addEventListener('blur', () => {
            // If the user explicitly wanted to leave, we do nothing.
            if (userIntendsToLeave) {
                // console.log(":wave: Voluntary exit from CodeMirror (Click outside or Tab/Esc).");
                return;
            }

            // Otherwise, we check who stole the focus
            setTimeout(() => {
                const thief = document.activeElement;
                const thiefTag = thief ? thief.tagName : "NULL";

                // Theft criteria: 
                // 1. IFRAME: Standard ads (like 'sas_0_iframe' seen in your logs)
                // 2. BODY: Some ads reset focus to body before loading
                // 3. NULL: Focus lost completely during transition
                const isAdTheft = (thiefTag === "IFRAME") || (thief === document.body) || (thief === null);

                if (isAdTheft) {
                    /* Uncomment below to debug focus theft */
                    // const time = new Date().toLocaleTimeString();
                    // console.group(`:rotating_light: CODEMIRROR FOCUS THEFT DETECTED AT ${time}`);
                    // console.warn(`Focus stolen by: <${thiefTag}> (ID: ${thief ? thief.id : 'N/A'})`);
                    
                    // COUNTER-MEASURE: Force focus back to CodeMirror input
                    cmInput.focus();
                    
                    /* Verify success */
                    // if (document.activeElement === cmInput) {
                    //     console.log(":white_check_mark: Success: Focus reclaimed!");
                    // } else {
                    //     console.error(":x: Failed: Browser blocked focus restoration.");
                    // }
                    // console.groupEnd();
                }
            }, 0);
        });
    }
})(); } catch (e) { window.flashbid.trackInjectionError(e, 'fix-textarea-tryit') }</script><script type="text/javascript">try { (function() {
  const iframeWrapper = document.querySelector('#container');
  if (iframeWrapper) {
    const sidebarDiv = document.createElement('div');
    sidebarDiv.id = 'sidebar';

    const adDiv = document.createElement('div');
    adDiv.id = 'sidebar-ads';

    sidebarDiv.appendChild(adDiv); // Add the ad div inside the sidebar

    iframeWrapper.insertAdjacentElement('afterend', sidebarDiv);
  } else {
    console.error('Error: Element with ID "iframecontainer" not found.');
  }
})(); } catch (e) { window.flashbid.trackInjectionError(e, 'create-sidebar-tryit') }</script><link rel="stylesheet" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/hbdbrk_6e8cafa08fbd3f46a8a9.css"><link rel="preload" as="script" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/dependencies.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"><style>:root{--cmp-color-primary:#0071f2;--cmp-color-primary-dark:#0065d9;--cmp-color-primary-darker:#005ac1;--cmp-color-primary-border:#0071f2;--cmp-color-primary-hover:#0065d9;--cmp-color-primary-active:#005ac1;--cmp-color-secondary:#c7ccd3;--cmp-color-secondary-border:#c7ccd3;--cmp-color-secondary-hover:#c7ccd3;--cmp-color-secondary-active:#c7ccd3;--cmp-color-tertiary:#c7ccd3;--cmp-color-tertiary-border:#c7ccd3;--cmp-color-tertiary-hover:#c7ccd3;--cmp-color-tertiary-active:#c7ccd3;--cmp-color-white:#fff;--cmp-color-grey-1:#f4f4f4;--cmp-color-grey-2:#eee;--cmp-color-grey-3:#e8eff9;--cmp-color-grey-4:#d2e0f3;--cmp-color-grey-5:#c7ccd3;--cmp-color-grey-6:#838b95;--cmp-color-grey-7:#2b333b;--cmp-color-grey-8:#2d3339;--cmp-color-grey-rgaa:#6f6f6f;--cmp-color-black:#050a0f;--cmp-color-backdrop:rgba(0,0,0,.5);--cmp-color-links:#0071f2;--cmp-color-links-hover:#0065d9;--cmp-layout-container-border-radius:20px;--cmp-layout-container-border-radius-mobile:8px;--cmp-layout-container-mobile-height:600px;--cmp-layout-container-mobile-width:100%;--cmp-layout-container-desktop-height:480px;--cmp-layout-container-desktop-width:770px;--cmp-layout-container-desktop-max-width:770px;--cmp-layout-container-desktop-max-height:480px;--cmp-layout-container-mobile-max-width:600px;--cmp-layout-container-mobile-max-height:600px;--cmp-spacing-1:4px;--cmp-spacing-2:8px;--cmp-spacing-3:12px;--cmp-spacing-4:16px;--cmp-spacing-5:20px;--cmp-spacing-6:24px;--cmp-spacing-7:32px;--cmp-spacing-8:40px;--cmp-spacing-9:50px;--cmp-margins-h1-bottom:var(--cmp-spacing-3);--cmp-paddings-layout-body:10px 10px 5px 18px;--cmp-colors-text-link:var(--cmp-color-primary-dark);--cmp-colors-text-link-hover:var(--cmp-color-primary-darker);--cmp-colors-text-link-discreet:#929292;--cmp-colors-text-link-discreet-hover:var(--cmp-color-grey-rgaa);--cmp-colors-background-body:var(--cmp-color-white);--cmp-colors-background-header:transparent;--cmp-colors-background-primary:var(--cmp-color-primary);--cmp-colors-background-primary-hover:var(--cmp-color-primary-dark);--cmp-colors-background-primary-active:var(--cmp-color-primary-darker);--cmp-colors-background-secondary:transparent;--cmp-colors-background-secondary-hover:var(--cmp-color-primary-dark);--cmp-colors-background-secondary-active:var(--cmp-color-primary-darker);--cmp-colors-background-tertiary:transparent;--cmp-colors-background-tertiary-hover:transparent;--cmp-colors-background-tertiary-active:transparent;--cmp-colors-background-quaternary:var(--cmp-color-grey-1);--cmp-colors-background-quaternary-hover:var(--cmp-color-grey-1);--cmp-colors-background-quaternary-active:var(--cmp-color-grey-1);--cmp-colors-text-default:var(--cmp-color-grey-8);--cmp-colors-text-h1:var(--cmp-color-black);--cmp-colors-text-on-primary:var(--cmp-color-white);--cmp-colors-text-on-secondary:var(--cmp-color-secondary);--cmp-colors-text-on-secondary-hover:var(--cmp-color-secondary);--cmp-colors-text-on-secondary-active:var(--cmp-color-secondary);--cmp-colors-text-on-tertiary:var(--cmp-color-secondary);--cmp-colors-text-on-tertiary-hover:var(--cmp-color-secondary);--cmp-colors-text-on-tertiary-active:var(--cmp-color-secondary);--cmp-colors-text-on-quaternary:var(--cmp-color-primary);--cmp-colors-text-on-quaternary-hover:var(--cmp-color-primary-dark);--cmp-colors-text-on-quaternary-active:var(--cmp-color-primary-darker);--cmp-colors-border-primary:var(--cmp-color-primary);--cmp-colors-border-secondary:var(--cmp-color-secondary);--cmp-colors-border-tertiary:var(--cmp-color-secondary);--cmp-colors-border-tertiary-hover:var(--cmp-color-secondary);--cmp-colors-border-tertiary-active:var(--cmp-color-secondary);--cmp-colors-border-quaternary:transparent;--cmp-colors-border-quaternary-hover:var(--cmp-color-primary);--cmp-colors-border-quaternary-active:var(--cmp-color-primary-dark);--cmp-colors-border-header:var(--cmp-color-grey-2);--cmp-colors-border-spinner:var(--cmp-color-primary);--cmp-colors-border-spinner-background:var(--cmp-color-grey-3);--cmp-components-navigation-height:76px;--cmp-components-navigation-height-mobile:218px;--cmp-components-button-padding:18px 24px;--cmp-components-button-border-radius:30px;--cmp-components-navigation-padding-mobile:18px 12px 0;--cmp-typography-align:left;--cmp-typography-align-h1:left;--cmp-typography-size-body:14px;--cmp-typography-size-h1:14px;--cmp-typography-weight-h1:400;--cmp-typography-weight-h1-bold:500;--cmp-layout-container-mobile-vh-pct:90;--cmp-template-1-components-button-refuse-top-position:-40px;--cmp-template-1-components-button-refuse-padding:8px 15px;--cmp-template-1-components-button-refuse-font-size:15px;--cmp-template-1-components-navigation-height-mobile:152px;--cmp-header-logo-height:40px;--cmp-template-2-container-shadow:0 25px 50px -12px rgba(0,0,0,.25);--cmp-template-2-decline-font-size:16px;--cmp-template-2-decline-font-size-mobile:14px;--cmp-template-2-header-padding:20px 32px;--cmp-template-2-header-padding-mobile:16px 20px;--cmp-external-elements-offset:0px;--cmp-external-close-btn-top:-45px}[data-template=external-decline]{--cmp-layout-container-mobile-max-height:575px}[data-template=footer-subscribe]{--cmp-paywall-footer-nav-height-mobile:152px}[data-template=header-decline]{--cmp-layout-container-border-radius:16px;--cmp-layout-container-border-radius-mobile:16px;--cmp-layout-container-mobile-max-height:none;--cmp-layout-container-mobile-vh-pct:96;--cmp-layout-container-desktop-height:575px;--cmp-layout-container-desktop-max-height:575px;--cmp-layout-container-desktop-width:768px;--cmp-layout-container-desktop-max-width:768px;--cmp-typography-size-body:15px;--cmp-typography-size-body-mobile:16px;--cmp-typography-size-h1:16px;--cmp-typography-size-h1-mobile:16px;--cmp-components-button-border-radius:9999px;--cmp-components-navigation-height-mobile:152px;--cmp-paddings-layout-body:16px 12px 12px 18px;--cmp-external-elements-offset:45px}.fast-cmp-spinner{animation:fast-cmp-spin 1.1s linear infinite;border:12px solid #e8eff9;border-left:12px solid #0071f2;border:12px solid var(--cmp-colors-border-spinner-background);border-left-color:var(--cmp-colors-border-spinner);border-radius:50%;font-size:16px;height:154px;left:50%;margin:-77px 0 0 -77px;position:absolute;top:50%;transform:translateZ(0);width:154px}@keyframes fast-cmp-spin{0%{transform:rotate(0deg)}to{transform:rotate(1turn)}}#fast-cmp-settings,.fast-cmp-container button{background-color:#f4f4f4;background-color:var(--cmp-color-grey-1);border:none;border-radius:30px;color:#2b333b;color:var(--cmp-color-grey-7);cursor:pointer;font-family:system-ui;font-weight:400;line-height:1;margin:0;padding:12px 24px;transition:all .2s ease}.fast-cmp-container button:disabled{cursor:default;opacity:.5}#fast-cmp-settings:not(:disabled):active,#fast-cmp-settings:not(:disabled):hover,.fast-cmp-container button:not(:disabled):active,.fast-cmp-container button:not(:disabled):hover{background-color:#eee;background-color:var(--cmp-color-grey-2);color:#2b333b;color:var(--cmp-color-grey-7)}#fast-cmp-root{height:100%;left:0;position:fixed;top:0;width:100%;z-index:2147483647}@supports (-webkit-touch-callout:none){#fast-cmp-root{height:-webkit-fill-available}}#fast-cmp-root>iframe{border:none;bottom:0;color-scheme:light;height:100%;left:0;position:relative;right:0;top:0;width:100%}#fast-cmp-backdrop{background:rgba(0,0,0,.5);background:var(--cmp-color-backdrop);bottom:0;left:0;position:fixed;right:0;top:0;z-index:-1}#fast-cmp-tracing{height:0;left:0;opacity:0;position:absolute;top:0;width:0;z-index:-1}#fast-cmp-settings{bottom:8px;font-size:11px;left:8px;opacity:1;padding:6px 9px;position:fixed;width:auto;z-index:2147483647}html[data-fast-cmp-locked]{min-height:100vh!important;min-height:calc(var(--fast-cmp-vh, 1vh)*100)!important}html[data-fast-cmp-locked] body{left:0;position:fixed!important;right:0;width:100%!important}</style><script type="text/javascript" async="" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/js"></script><script type="text/javascript" async="" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/hbdbrk_6e8cafa08fbd3f46a8a9_m.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script><script async="" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/gtm.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script><script type="text/javascript" async="" charset="UTF-8" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/fast-cmp-stub.modern.d4db463832ad73186f02.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>
<title>&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools</title>
<meta name="viewport" content="width=device-width">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<script data-cfasync="false" data-no-optimize="1" data-wpmeteor-nooptimize="true" nowprocket="">window.FAST_CMP_OPTIONS={domainUid:"849c868d-5fd6-58f9-8963-b1468ae3b279",countryCode:"NO",jurisdiction:"tcfeuv2",customOpener: true,policyUrl:"https://www.w3schools.com/about/about_privacy.asp",displaySynchronous:!1,publisherName:"W3Schools",publisherLogo:function(r){return r.createElement("img",{src:"https://www.w3schools.com/images/w3schools_logo_500_04AA6D.webp",height:"40"})},bootstrap:{excludedIABVendors:[],excludedGoogleVendors:[]},custom:{vendors:[]},},function(){var o={484:function(r){window.FAST_CMP_T0=Date.now(),window.FAST_CMP_QUEUE={},window.FAST_CMP_QUEUE_ID=0,r.exports={name:"light",handler:function(){var r=Array.prototype.slice.call(arguments);if(!r.length)return Object.values(window.FAST_CMP_QUEUE);"ping"===r[0]?"function"==typeof r[2]&&r[2]({cmpLoaded:!1,cmpStatus:"stub",apiVersion:"2.0",cmpId:parseInt("388",10)}):window.FAST_CMP_QUEUE[window.FAST_CMP_QUEUE_ID++]=r}}}},n={};function e(r){return(e="function"==typeof Symbol&&"symbol"==typeof Symbol.iterator?function(r){return typeof r}:function(r){return r&&"function"==typeof Symbol&&r.constructor===Symbol&&r!==Symbol.prototype?"symbol":typeof r})(r)}var r,a=function r(e){var a=n[e];if(void 0!==a)return a.exports;var t=n[e]={exports:{}};return o[e](t,t.exports,r),t.exports}(484),i="__tcfapiLocator",c=window,t=c;for(;t;){try{if(t.frames[i]){r=t;break}}catch(o){}if(t===c.top)break;t=t.parent}if("custom"!==c.FAST_CMP_HANDLER)for(var s in r?(c.__tcfapi=a.handler,c.FAST_CMP_HANDLER=a.name):(function r(){var e=c.document,a=!!c.frames[i];if(!a)if(e.body){var t=e.createElement("iframe");t.style.cssText="display:none",t.name=i,e.body.appendChild(t)}else setTimeout(r,5);return!a}(),c.__tcfapi=a.handler,c.FAST_CMP_HANDLER=a.name,c.addEventListener("message",function(t){var o="string"==typeof t.data,r={};if(o)try{r=JSON.parse(t.data)}catch(t){}else r=t.data;var n="object"===e(r)?r.__tcfapiCall:null;n&&window.__tcfapi(n.command,n.version,function(r,e){var a={__tcfapiReturn:{returnValue:r,success:e,callId:n.callId}};t&&t.source&&t.source.postMessage&&t.source.postMessage(o?JSON.stringify(a):a,"*")},n.parameter)},!1)),window.FAST_CMP_QUEUE||{})c.__tcfapi.apply(null,window.FAST_CMP_QUEUE[s])}()</script>
<script data-cfasync="false" data-no-optimize="1" data-wpmeteor-nooptimize="true" nowprocket="" async="" charset="UTF-8" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/fast-cmp-stub.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>
<script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/uic.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script><script type="text/javascript" async="" charset="UTF-8" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/crossfire.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>

<script data-cfasync="false" type="text/javascript">
var subjectFolder = location.pathname;
subjectFolder = subjectFolder.replace("/", "");
if (subjectFolder.startsWith("python/") == true ) {
  if (subjectFolder.includes("/numpy/") == true ) {
    subjectFolder = "numpy/"
  } else if (subjectFolder.includes("/pandas/") == true ) {
      subjectFolder = "pandas/"
  } else if (subjectFolder.includes("/scipy/") == true ) {
      subjectFolder = "scipy/"
  }
}
subjectFolder = subjectFolder.substr(0, subjectFolder.indexOf("/"));
</script>
<script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/uic_prov.v1.5.6.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>
<script data-cfasync="false" type="text/javascript">
uic_prov_pre("tryit","",subjectFolder);
</script><script type="text/javascript" async="" data-cfasync="false" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/55f786fc-6e0e-5368-ade6-451e5d54251d.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>
<meta property="og:image" content="https://www.w3schools.com/images/w3schools_logo_436_2.png">
<meta property="og:image:type" content="image/png">
<meta property="og:image:width" content="436">
<meta property="og:image:height" content="228">
<meta property="og:title" content="W3Schools online HTML editor">
<meta property="og:description" content="The W3Schools online code editor allows you to edit code and view the result in your browser">
<link rel="stylesheet" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/w3css.v6.0.8.css">
<link rel="stylesheet" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/main.v1.0.9.css">
<link rel="stylesheet" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/tryit_langs.css">
<script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/tryit_langs.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>
<link rel="icon" href="https://www.w3schools.com/favicon.ico">
<link rel="apple-touch-icon" sizes="180x180" href="https://www.w3schools.com/apple-touch-icon.png">
<link rel="icon" type="image/png" sizes="32x32" href="https://www.w3schools.com/favicon-32x32.png">
<link rel="icon" type="image/png" sizes="16x16" href="https://www.w3schools.com/favicon-16x16.png">
<link rel="manifest" href="https://www.w3schools.com/site.webmanifest" crossorigin="use-credentials">
<link rel="mask-icon" href="https://www.w3schools.com/safari-pinned-tab.svg" color="#04aa6d">
<meta name="msapplication-TileColor" content="#00a300">
<meta name="theme-color" content="#ffffff">
<link rel="stylesheet" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/codemirror.css">
<script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/codemirror.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>
<script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/codemirror_jsx.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>

<link rel="stylesheet" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/sparteo.css">
<!-- Google Tag Manager -->
<script>
(function(w,d,s,l,i){w[l]=w[l]||[];w[l].push({'gtm.start':
new Date().getTime(),event:'gtm.js'});var f=d.getElementsByTagName(s)[0],
j=d.createElement(s),dl=l!='dataLayer'?'&l='+l:'';j.async=true;j.src=
'https://www.googletagmanager.com/gtm.js?id='+i+dl;f.parentNode.insertBefore(j,f);
})(window,document,'script','dataLayer','GTM-KTCFC3S');
</script>
<!-- End Google Tag Manager -->
<script data-cfasync="false" type="text/javascript">
if (window.addEventListener) {              
    window.addEventListener("resize", browserResize);
} else if (window.attachEvent) {                 
    window.attachEvent("onresize", browserResize);
}
var xbeforeResize = window.innerWidth;

function browserResize() {
    var afterResize = window.innerWidth;
    if ((xbeforeResize < (970) && afterResize >= (970)) || (xbeforeResize >= (970) && afterResize < (970)) ||
        (xbeforeResize < (728) && afterResize >= (728)) || (xbeforeResize >= (728) && afterResize < (728)) ||
        (xbeforeResize < (468) && afterResize >= (468)) ||(xbeforeResize >= (468) && afterResize < (468))) {
        xbeforeResize = afterResize;
        uic_prov_run();
    }
    if (window.screen.availWidth <= 768) {
      restack(window.innerHeight > window.innerWidth);
    }
    fixDragBtn();
    showFrameSize();  
  
      
}
var fileID = "";
</script>
<style>
* {
  -webkit-box-sizing: border-box;
  -moz-box-sizing: border-box;
  box-sizing: border-box;
}
body {
  color:#000000;
  margin:0px;
  font-size:100%;
}
.trytopnav {
  height:48px;
  overflow:hidden;
  min-width:380px;
  position:absolute;
  width:100%;
  top:99px;

  background-color:#E7E9EB;
}
.topnav-icons {
  margin-right:8px;
}
.trytopnav a,.trytopnav button {
  color:#999999;
}
.w3-bar .w3-bar-item:hover {
  color:#757575 !important;
}
a.w3schoolslink {
  padding:0 !important;
  display:inline !important;
}
a.w3schoolslink:hover,a.w3schoolslink:active {
  text-decoration:underline !important;
  background-color:transparent !important;
}
#dragbar{
  position:absolute;
  cursor: col-resize;
  z-index:3;
  padding:5px;
}
#shield {
  display:none;
  top:0;
  left:0;
  width:100%;
  position:absolute;
  height:100%;
  z-index:4;
}
#framesize {
  font-family: 'Montserrat', 'Source Sans Pro', sans-serif;
  font-size: 14px;
}
#container {
  background-color:#E7E9EB;
  width:100%;
  overflow:auto;
  position:absolute;
  top:144px;

  bottom:0;
  height:auto;
}
#textareacontainer, #iframecontainer {
  float:left;
  height:100%;
  width:50%;
}

#textarea, #textarea2, #iframe {
  height:100%;
  width:100%;
  padding-bottom:10px;
  padding-top:1px;
}
#textarea {
  padding-left:10px;
  padding-right:5px;  
}
#iframe {
  padding-left:5px;
  padding-right:10px;  
  position:relative;  
  
}
#textareawrapper {
  width:100%;
  height:100%;
  
  overflow:auto;
  
  background-color: #ffffff;
  position:relative;
  
    box-shadow:0 1px 3px rgba(0,0,0,0.12), 0 1px 2px rgba(0,0,0,0.24);
  
}
#iframewrapper {
  width:100%;
  height:100%;
  -webkit-overflow-scrolling: touch;
  background-color: #ffffff;
  
    box-shadow:0 1px 3px rgba(0,0,0,0.12), 0 1px 2px rgba(0,0,0,0.24);
  
}
#textareaCode, #textareaCode2 {
  background-color: #ffffff;
  font-family: consolas,Menlo,"courier new",monospace;
  font-size:15px;
  height:100%;
  width:100%;
  padding:8px;
  resize: none;
  border:none;
  line-height:normal;    
}
/*
  .localhostcontainer {
    position:absolute;
    width:auto;
    right:0;
    left:0;
    z-index:2;
    padding:4px 12px;
    border-bottom:1px solid #d9d9d9;
    background-color:#E7E9EB;
  }
  .localhostdiv {
    overflow:hidden;
    font-family:arial;
    border:1px solid #d9d9d9;
    background-color:#fff;
    font-size:14px;
    padding-left:10px;
  }
*/

.localhostoutercontainer {
  position: absolute;
  width: auto;
  left:5px;
  right:10px;
  background-color: #E7E9EB;
  height: 30px;
  z-index: 9;
}
.localhostoutercontainer.horizontal {
  left:10px;
}
.localhostcontainer {
  position:relative;
  width:auto;
  right:0;
  left:0;
  z-index:2;
  xpadding:6px 12px;
  xxborder-bottom:1px solid #d9d9d9;
  background-color:#F1F1F1;
  background-color:#38444d;
  border-top-right-radius:10px;
  border-top-left-radius:10px;
  overflow:hidden;
  padding-top:4px;
}
.localhostdiv {
  overflow:hidden;
  font-family:arial;
  color:#000;
  background-color:#fff;
  font-size:15px;
  padding-left:10px;
  border-radius:20px;
  width:60%;
  float:left;
  font-family: consolas,Menlo,"courier new",monospace;  
}
.localhostbuttoncontainer {
  width:20%;
  min-width:100px;
  color:#ffc107;
  float:left;  
  font-size:16px;
  overflow:auto;
}
div.localhostbuttoncontainer span{
  display:inline-block;
  color:#ffc107;
  position:relative;
  padding-bottom:4px;
  padding-left:2px;  
}

div.localhostbuttoncontainer span:first-child{
  color:#dc3545;
  padding-left:12px;

}
div.localhostbuttoncontainer span:last-child{
  color:#04AA6D;
  padding-left:2px;    
}

body.darktheme .localhostoutercontainer {
  background-color: #38444d;
}
body.darktheme .localhostcontainer {
  background-color:rgb(21,32,43)
}

body.darktheme .localhostdiv {
  border:1px solid #595959;
  background-color:#ffffff;
}

/**/


  #filenamecontainer {
    position:absolute;
    text-align:center;
    z-index:4;
    width:100%;
  }
  #filenamecontainer span {
    opacity:0.9;
    padding:1px 6px;
    font-family:Consolas;
    background-color:#E7E9EB;
    font-size:16px;
  }
  body.darktheme #filenamecontainer span {
    background-color:#555555;
    color:#E7E9EB;
  }

.CodeMirror.cm-s-default {
  line-height:normal;
  padding: 4px;
  
  height:100%;
  width:100%;
}

#iframeResult, #iframeSource {
  background-color: #ffffff;
  
  
  height:100%;
  width:100%;  
}

#stackV {background-color:#999999;}
#stackV:hover {background-color:#BBBBBB !important;}
#stackV.horizontal {background-color:transparent;}
#stackV.horizontal:hover {background-color:#BBBBBB !important;}
#stackH.horizontal {background-color:#999999;}
#stackH.horizontal:hover {background-color:#999999 !important;}
#textareacontainer.horizontal,#iframecontainer.horizontal{
  height:50%;
  float:none;
  width:100%;
}


#textarea.horizontal{
  height:100%;
  padding-left:10px;
  padding-right:10px;
}
#iframe.horizontal{
  height:100%;
  padding-right:10px;
  padding-bottom:10px;
  padding-left:10px;  
}
#container.horizontal{
  min-height:200px;
  margin-left:0;
}
#tryitLeaderboard {
  overflow:hidden;
  text-align:center;
  margin-top:5px;
  height:90px;
}
.w3-dropdown-content {width:350px}

#breadcrumb ul {
  font-family:'Montserrat', 'Source Sans Pro', sans-serif;
  list-style: none;
  display: inline-table;
  padding-inline-start: 1px;
  font-size: 12px;
  margin-block-start: 6px;
  margin-block-end: 6px;	
}
#breadcrumb li {
  display: inline;
}
#breadcrumb a {
  float: left;
  background: #E7E9EB;
  padding: 3px 10px 3px 20px;
  position: relative;
  margin: 0 5px 0 0; 
  text-decoration: none;
  color: #555;
}
#breadcrumb a:after {
  content: "";  
  border-top: 12px solid transparent;
  border-bottom: 12px solid transparent;
  border-left: 12px solid #E7E9EB;
  position: absolute; 
  right: -12px;
  top: 0;
  z-index: 1;
}
#breadcrumb a:before {
  content: "";  
  border-top: 12px solid transparent;
  border-bottom: 12px solid transparent;
  border-left: 12px solid #fff;
  position: absolute; 
  left: 0; 
  top: 0;
}
#breadcrumb ul li:first-child a:before {
  display: none; 
}
#breadcrumb ul:last-child li{
  padding-right: 5px;
}
#breadcrumb ul li a:hover {
  background: #04AA6D;
  color:#fff;
}
#breadcrumb ul li a:hover:after {
  border-left-color: #04AA6D;
  color:#fff;
}
#breadcrumb li:last-child {
  display: inline-block!important;
  margin-top: 3px!important;
}
#runbtn {
  background-color:#04AA6D;
  color:white;
  font-family: 'Source Sans Pro', sans-serif;
  font-size:18px;
  padding:6px 25px;
  margin-top:3px;
  border-radius:5px;
  word-spacing:10px;
}
#runbtn:hover {
  background-color: #059862 !important;
  color:white!important;
}
#getwebsitebtn {
  background-color:#04AA6D;
  font-family: 'Source Sans Pro', sans-serif;  
  color: white;
  font-size: 18px;
  padding:6px 15px;
  margin-top:3px;
  margin-right: 10px;
  display: block;
  float: right;
  border-radius: 5px;
}
#getwebsitebtn:hover {
  background-color: #059862 !important;
  color:white!important;
}

@media screen and (max-width: 727px) {
  #breadcrumb {display:none;}
  #tryhome  {display:block;}
}
@media screen and (max-width: 467px) {
  .w3-dropdown-content {width:100%}
}
@media only screen and (max-device-width: 768px) {
  #iframewrapper {overflow: auto;}
  #container     {min-width:310px;}
  .stack         {display:none;}
  #tryhome       {display:block;}
  .trytopnav     {min-width:310px;}  
}

#iframewrapper {
	
}

/*
  .tabs-container {
  height:100%;
  overflow:auto;
  }
  .tabs {
    list-style-type: none;
    padding: 0;
    margin: 0;
    background-color:#E7E9EB;
    
  }
  .tab {
    padding: 5px 10px;
    background: #ddd;
    width: fit-content;
    display: inline-block;
    border-top-left-radius: 10px;
    border-top-right-radius: 10px;            
  
    }
  .tab.active {
    background: #fff;
  }
  
  .tab-pane {
    display: none;
  }
  .tab-pane.active { 
    display: block;
  }
*/

.tabitem, #resttab {
  position:absolute;
  z-index:2;
  font-family: Consolas, 'Source Code Pro', Menlo, Monaco, 'Andale Mono', 'Ubuntu Mono', monospace;
  padding:4px 15px;  
  width:70px;
  cursor:pointer;
}

/*  
#progqcstab {
  width:120px;
  left:0;
}
#prog2qcstab {
  width:100px;
  left:120px;
}
#childtemplatetab {
  width:150px;
  left:220px;
}
*/
.tabitem {
  background-color:lightgray;  
  color:#000;
  border-top-left-radius:5px;
  border-top-right-radius:5px;
  border: 1px solid #E7E9EB;
  border-bottom:none;
}
#resttab {
  cursor:default;
  z-index:1;
  background-color:#E7E9EB;
  border-bottom: 1px solid #E7E9EB;
  width:100%;
  left:0px;
}
.tabitem.tabselected{
  background-color:#ffffff;  
  border: 1px solid #ffffff;
}
.tabitem:hover {
  background-color:#bfbfbf;;
}
.tabitem.tabselected:hover {
  background-color:#ffffff;;
}

.darktheme .tabitem {
  background-color: #4b5b68;
  color: #ffffff !important;
  border: 1px solid #444;
  border-bottom-color:rgb(21,32,43);
}
.darktheme .tabitem.tabselected{
  background-color:rgb(21,32,43);  
  border: 1px solid rgb(21,32,43);
}
.darktheme .tabitem:hover {
  background-color: #404e59;
}
.darktheme .tabitem.tabselected:hover{
  background-color:rgb(21,32,43);  
}
.darktheme #resttab {
  background-color:#38444d;
  border-bottom: 1px solid #38444d;  
}

/**/
.fa {
  padding: 10px 10px!important;
}
a.topnav-icons, a.topnav-icons.fa-home, a.topnav-icons.fa-menu, button.topnav-icons.fa-adjust {
    font-size: 28px!important;
}
.darktheme #breadcrumb li {
  color:#fff;
}
.darktheme #breadcrumb a {
  background:#616161;
  background-color:#38444d;  
  color: #ddd;
}	
.darktheme #breadcrumb a:after {
  border-left: 12px solid #616161;
  border-left: 12px solid #38444d; 
}
.darktheme #breadcrumb a:before {
  border-left: 12px solid rgb(40, 44, 52);
  border-left: 12px solid #1d2a35;  
}
.darktheme .currentcrumb {
  color:#ddd;
}

body.darktheme {
  background-color:rgb(40, 44, 52);
  background-color:#1d2a35;
}
body.darktheme #tryitLeaderboard{
  background-color:rgb(40, 44, 52);
  background-color:#1d2a35;  
}
body.darktheme .trytopnav{
  background-color:#616161;
  background-color:#38444d;
  color:#dddddd;
}
body.darktheme #container {
  background-color:#616161;
  background-color:#38444d;
}
body.darktheme .trytopnav a {
  color:#dddddd;
}
body.darktheme #textareaCode {
  background-color:rgb(40, 44, 52);
  color:#fff;
}

body.darktheme #textareawrapper {
  background-color:rgb(21,32,43);
}
body.darktheme .tabs {
    background-color:#38444d;
  }
body.darktheme .tab {
    background: rgb(21,32,43);
    color:#fff;
    opacity:0.5;
    }
body.darktheme .tab.active {
    background: rgb(21,32,43);
    color:#fff;    
    opacity:1;
  }

body.darktheme ::-webkit-scrollbar {width:12px;height:3px;}
body.darktheme ::-webkit-scrollbar-track-piece {background-color:#000;}
body.darktheme ::-webkit-scrollbar-thumb {height:50px;background-color: #616161; background-color:#38444d;}
body.darktheme ::-webkit-scrollbar-thumb:hover {background-color: #aaaaaa;background-color: #4b5b68}


/*
#file1filetab, #resttab {
  position:absolute;
  z-index:2;
  font-family:arial;
  padding:4px 12px;
}
#file1filetab {
  width:auto;
  left:0;
  border-top-left-radius: 10px;
  border-top-right-radius: 10px;            
}
#resttab {
  z-index:1;
  background-color:#E7E9EB;
  width:100%;
  left:0px;
}
.tabitem {
  background-color:#eaeaea;
}
.tabitem.tabselected{ 
  background-color:#fff;
}
.darktheme .tabitem {
  background-color:#444;
}
.darktheme .tabitem.tabselected{
  background-color:rgb(21,32,43);
}
.darktheme #resttab {
  background-color:#38444d;
}
*/
.darktheme #file1filetab {
  border-right:1px solid rgb(21,32,43);
}

</style>
<!--[if lt IE 8]>
<style>
#textareacontainer, #iframecontainer {width:48%;}
#container {height:500px;}
#textarea, #iframe {width:90%;height:450px;}
#textareaCode, #textareaCode2, #iframeResult, .codewindow {height:450px;}
.stack {display:none;}
</style>
<![endif]-->
<link type="text/css" rel="stylesheet" charset="UTF-8" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/m=el_main_css"><script type="text/javascript" async="" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/dependencies.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script><link rel="stylesheet" type="text/css" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/slideup_6951e2edb4f41c6c5e0d.css"><script type="text/javascript">try { (function() {
  var mapping = {
    "html/html_tables.asp": {
      "VID": "xld_S2fQjTi"
    },
    "whatis/whatis_aws_aurora.asp": {
      "VID": "HJugepoRINq"
    },
    "whatis/whatis_aws_dynamodb.asp": {
      "VID": "GoOJspuckGz"
    },
    "whatis/whatis_aws_rds.asp": {
      "VID": "D2k0cmi9lRU"
    },
    "whatis/whatis_aws_cloudfront.asp": {
      "VID": "3EAhpN6MTQz"
    },
    "whatis/whatis_aws_ec2.asp": {
      "VID": "gpPSNAlJcqa"
    },
    "whatis/whatis_aws_sns.asp": {
      "VID": "wGdmDUnCO1E"
    },
    "whatis/whatis_aws_auto_scaling.asp": {
      "VID": "Ti1jV5A6KsS"
    },
    "whatis/whatis_aws_elastic_beanstalk.asp": {
      "VID": "H7nqf8zDMxO"
    },
    "whatis/whatis_aws_iam.asp": {
      "VID": "_zvCIfEciQ_"
    },
    "whatis/whatis_aws_personalize.asp": {
      "VID": "HyEtPYCzLhb"
    },
    "whatis/whatis_aws_rekognition.asp": {
      "VID": "2N7BSUnQc4-"
    },
    "whatis/whatis_aws_quicksight.asp": {
      "VID": "BOezIyrwEVB"
    },
    "whatis/whatis_aws_polly.asp": {
      "VID": "nElkXobFgnu"
    },
    "whatis/whatis_aws_pinpoint.asp": {
      "VID": "oqP-FyWDU_a"
    },
    "aws/aws_cloudessentials_intro.php": {
      "VID": "7uzlD7AHV6q"
    },
    "aws/aws_cloudessentials_cloudcomputing.php": {
      "VID": "dNs3oxRHFah"
    },
    "aws/aws_cloudessentials_ec2intro.php": {
      "VID": "RlymjQJgx8n"
    },
    "aws/aws_cloudessentials_ec2instancetypes.php": {
      "VID": "BKtUXbIlc6w"
    },
    "aws/aws_cloudessentials_ec2pricing.php": {
      "VID": "9Vyem1OjN6C"
    },
    "aws/aws_cloudessentials_ec2scaling.php": {
      "VID": "jJxW-oRvgal"
    },
    "aws/aws_cloudessentials_ec2autoscaling.php": {
      "VID": "fariG5EWYvS"
    },
    "aws/aws_cloudessentials_ec2elasticloadbalancing.php": {
      "VID": "R32uh8Pv5-U"
    },
    "aws/aws_cloudessentials_messagingandqueuing.php": {
      "VID": "RHt_UwOMiuK"
    },
    "aws/aws_cloudessentials_awssns.php": {
      "VID": "wGdmDUnCO1E"
    },
    "aws/aws_cloudessentials_awssqs.php": {
      "VID": "TdbTzotKcuD"
    },
    "aws/aws_cloudessentials_awsserverless.php": {
      "VID": "E8SnFjah-VY"
    },
    "aws/aws_cloudessentials_awsecs.php": {
      "VID": "yHdiWQMUOcz"
    },
    "aws/aws_cloudessentials_awsfargate.php": {
      "VID": "OuTFAMDl6e4"
    },
    "aws/aws_cloudessentials_awsfirstrecap.php": {
      "VID": "vg1rMW7JBUP"
    },
    "aws/aws_cloudessentials_awsinfrastructure.php": {
      "VID": "6uUH5e9tYps"
    },
    "aws/aws_cloudessentials_awsregions.php": {
      "VID": "nLi5WbkaT1l"
    },
    "aws/aws_cloudessentials_awsavailabilityzones.php": {
      "VID": "ylp2bs4cSeq"
    },
    "aws/aws_cloudessentials_awsedgelocations.php": {
      "VID": "CI1kNiCS-QO"
    },
    "aws/aws_cloudessentials_awsprovision.php": {
      "VID": "4WvIEa8RBDg"
    },
    "aws/aws_cloudessentials_awsprovisionservices.php": {
      "VID": "9m6BHeuaWx3"
    },
    "aws/aws_cloudessentials_awsbeanstalk.php": {
      "VID": "H7nqf8zDMxO"
    },
    "aws/aws_cloudessentials_awscloudformation.php": {
      "VID": "jFa_MwZHQXJ"
    },
    "aws/aws_cloudessentials_awssecondrecap.php": {
      "VID": "WwJKbTHgx2t"
    },
    "aws/aws_cloudessentials_awsnetworking.php": {
      "VID": "8R3W_cq7kGE"
    },
    "aws/aws_cloudessentials_awsconnectivity.php": {
      "VID": "F5XEmYay8qH"
    },
    "aws/aws_cloudessentials_awssubnetandaccess.php": {
      "VID": "b7JFI9BT2dK"
    },
    "aws/aws_cloudessentials_awsglobalnetworking.php": {
      "VID": "95NmX6MZ2F-"
    },
    "aws/aws_cloudessentials_awsthirdrecap.php": {
      "VID": "k7excPlwByJ"
    },
    "aws/aws_cloudessentials_storageanddatabases_introduction.php": {
      "VID": "uQxCdjSpATE"
    },
    "aws/aws_cloudessentials_instancestores.php": {
      "VID": "6rH0K3xl6sf"
    },
    "aws/aws_cloudessentials_amazonsimplestorageservice.php": {
      "VID": "h0ymQYsPkoI"
    },
    "aws/aws_cloudessentials_comparingamazonebsandamazons3.php": {
      "VID": "2kRKPV3OnWh"
    },
    "aws/aws_cloudessentials_amazonelasticfilesystem.php": {
      "VID": "cH2-QnroKgp"
    },
    "aws/aws_cloudessentials_amazonrds.php": {
      "VID": "4UswIr_zaWP"
    },
    "aws/aws_cloudessentials_amazondynamodb.php": {
      "VID": "IKah-IpRv4w"
    },
    "aws/aws_cloudessentials_comparingamazonrdsandamazondynamodb.php": {
      "VID": "tcI3QeaMj_F"
    },
    "aws/aws_cloudessentials_amazonredshift.php": {
      "VID": "SIzDb2sMtp3"
    },
    "aws/aws_cloudessentials_awsdms.php": {
      "VID": "Pu1xzb_dWmg"
    },
    "aws/aws_cloudessentials_additionaldatabaseservices.php": {
      "VID": "QS9lCQ5wcNr"
    },
    "aws/aws_cloudessentials_storageanddatabases_recap.php": {
      "VID": "NtOEoc7P5yl"
    },
    "aws/aws_cloudessentials_ma_intro.php": {
      "VID": "m8SyQkoFW7i"
    },
    "aws/aws_cloudessentials_ma_cloudwatch.php": {
      "VID": "dpT7PkNmVG3"
    },
    "aws/aws_cloudessentials_ma_cloudtrail.php": {
      "VID": "iW4vD9m_xlo"
    },
    "aws/aws_cloudessentials_ma_trustedadvisor.php": {
      "VID": "Y_wFAnoPlGB"
    },
    "aws/aws_cloudessentials_ma_recap.php": {
      "VID": "uOn2wcyxa7E"
    },
    "aws/aws_cloudessentials_ps_intro.php": {
      "VID": "ASvZDow2O93"
    },
    "aws/aws_cloudessentials_ps_freetier.php": {
      "VID": "h-pezYRWGEU"
    },
    "aws/aws_cloudessentials_ps_billingdashboard.php": {
      "VID": "DALuly9P0gU"
    },
    "aws/aws_cloudessentials_ps_consolidatedbilling.php": {
      "VID": "U9hYWsqG3tg"
    },
    "aws/aws_cloudessentials_ps_budgets.php": {
      "VID": "dZYvyclJTfN"
    },
    "aws/aws_cloudessentials_ps_costexplorer.php": {
      "VID": "WGpwfeMN9Pi"
    },
    "aws/aws_cloudessentials_ps_supportplans.php": {
      "VID": "RswKXEarQft"
    },
    "aws/aws_cloudessentials_ps_marketplace.php": {
      "VID": "v86sy2EAcTa"
    },
    "aws/aws_cloudessentials_ps_recap.php": {
      "VID": "Z8TBRQyqnpt"
    },
    "aws/aws_cloudessentials_sec_securityintroduction.php": {
      "VID": "YpEhP9a5wFd"
    },
    "aws/aws_cloudessentials_sec_sharedresponsibilitymodel.php": {
      "VID": "2yiNa0kAJLE"
    },
    "aws/aws_cloudessentials_sec_userpermissionsandaccess.php": {
      "VID": "McXfymKHR3D"
    },
    "aws/aws_cloudessentials_sec_awsorganizations.php": {
      "VID": "clEFkH_htcw"
    },
    "aws/aws_cloudessentials_sec_compliance.php": {
      "VID": "Ktgwmau1k52"
    },
    "aws/aws_cloudessentials_sec_denialofserviceattacks.php": {
      "VID": "JHhyu40kv75"
    },
    "aws/aws_cloudessentials_sec_additionalsecurityservices.php": {
      "VID": "cpZLtMBRHY5"
    },
    "aws/aws_cloudessentials_sec_awssixthrecap.php": {
      "VID": "NBgzKIljY5J"
    },
    "aws/aws_cloudessentials_mig_migrationandinnovationintroduction.php": {
      "VID": "YAZRn2Ngauk"
    },
    "aws/aws_cloudessentials_mig_awscaf.php": {
      "VID": "FtzqTmR0N6M"
    },
    "aws/aws_cloudessentials_mig_migrationstrategies.php": {
      "VID": "3oDp7-rkvLV"
    },
    "aws/aws_cloudessentials_mig_awssnowfamily.php": {
      "VID": "qb8-lSBjNci"
    },
    "aws/aws_cloudessentials_mig_innovationwithaws.php": {
      "VID": "FfKtUCGq5OS"
    },
    "aws/aws_cloudessentials_mig_eightrecap.php": {
      "VID": "UwviEVGfkFq"
    },
    "aws/aws_cloudessentials_clo_thecloudjourney.php": {
      "VID": "dYfdv1Iwxu2"
    },
    "aws/aws_cloudessentials_clo_awswellarchitectedframework.php": {
      "VID": "4vn8Mz72s_O"
    },
    "aws/aws_cloudessentials_clo_benefitsoftheawscloud.php": {
      "VID": "VvRqhiFWYAE"
    },
    "aws/ml/index.php": {
      "VID": "potJN21ArwB"
    },
    "aws/ml/aws_math_vectors_intro.php": {
      "VID": "dl1itIJ3SQa"
    },
    "aws/ml/aws_math_vectors_andmatrices.php": {
      "VID": "VpfnL3veybV"
    },
    "aws/ml/aws_math_vectors_columnvectors.php": {
      "VID": "OH-tvNm3yFD"
    },
    "aws/ml/aws_math_vectors_measuresofmagnitude.php": {
      "VID": "wFfOXDoEhxu"
    },
    "aws/ml/aws_math_vectors_incode.php": {
      "VID": "SlIx9jJihFR"
    },
    "aws/ml/aws_math_matrices_linearalgebra.php": {
      "VID": "RemTX7zr1hY"
    },
    "aws/ml/aws_math_matrices_motivation.php": {
      "VID": "zQN5hk4Wjb0"
    },
    "aws/ml/aws_math_matrices_dotproducts.php": {
      "VID": "svGZV5d7lzN"
    },
    "aws/ml/aws_math_matrices_matrixmultiplication.php": {
      "VID": "xQhoglf4YyV"
    },
    "aws/ml/aws_math_matrices_thehadamardproduct.php": {
      "VID": "O-AznELqGUm"
    },
    "aws/ml/aws_math_matrices_productproperties.php": {
      "VID": "HoLCzBdh4Ji"
    },
    "aws/ml/aws_math_matrices_geomatrixoperation.php": {
      "VID": "kvBt40QW7SX"
    },
    "aws/ml/aws_math_matrices_determinantcomputation.php": {
      "VID": "hiU_FeH3Yhw"
    },
    "aws/ml/aws_math_matrices_invertibility.php": {
      "VID": "dOlG1CyJ4Ih"
    },
    "aws/ml/aws_math_matrices_lineardependence.php": {
      "VID": "axofX5uU_8m"
    },
    "aws/serverless/aws_serverless_intro.php": {
      "VID": "a2qXQ059VPO"
    },
    "aws/serverless/aws_serverless_thinkingserverless.php": {
      "VID": "gnwgt14hCXG"
    },
    "aws/serverless/aws_serverless_asynceventsubmissionwithansqsqueue.php": {
      "VID": "OYmbOiqAo6N"
    },
    "aws/serverless/aws_serverless_awsstepfunctions.php": {
      "VID": "kh1FWYJOqLl"
    },
    "aws/serverless/aws_serverless_clientpollingpattern.php": {
      "VID": "G_y0xaCF3R9"
    },
    "aws/serverless/aws_serverless_webhookpatternwithamazonsns.php": {
      "VID": "LQg81_sJxDM"
    },
    "aws/serverless/aws_serverless_websocketpatternwithapigateway.php": {
      "VID": "1leGiE8NDC5"
    },
    "aws/serverless/aws_serverless_websocketpatternwithawsappsync.php": {
      "VID": "hpLD2WAbKxU"
    },
    "aws/serverless/aws_serverless_claimcheckpattern.php": {
      "VID": "IHDoZNCp6ac"
    },
    "aws/serverless/aws_serverless_dataprocessingwithamazonkinesis.php": {
      "VID": "OLM2_vkRWDp"
    },
    "aws/serverless/aws_serverless_kinesisdatastreamsvskinesisdatafirehose.php": {
      "VID": "upUOagzCESf"
    },
    "aws/serverless/aws_serverless_streamingvsmessagingfordataprocessing.php": {
      "VID": "l7LN26EQKGp"
    },
    "aws/serverless/aws_serverless_failuremanagementineventdrivenarchitectures.php": {
      "VID": "P2H5YDZanx3"
    },
    "aws/serverless/aws_serverless_errorhandlingforsyncandasyncevents.php": {
      "VID": "7SP8v5jgEV1"
    },
    "aws/serverless/aws_serverless_errorhandlingforstreambasedevents.php": {
      "VID": "D4ZpTP3aFJ8"
    },
    "aws/serverless/aws_serverless_failedeventdestinations.php": {
      "VID": "lJPMudalAQR"
    },
    "aws/serverless/aws_serverless_errorhandlingwithamazonsqs.php": {
      "VID": "DtATnQazyVM"
    },
    "aws/serverless/aws_serverless_stepfunctionsforfailuremanagement.php": {
      "VID": "xSKqMif93YH"
    },
    "aws/serverless/aws_serverless_failuremanagementwithdeadletterqueues.php": {
      "VID": "BcCdyQrtTko"
    },
    "aws/serverless/aws_serverless_distributedtracingwithawsxray.php": {
      "VID": "PJQYvjPaTug"
    },
    "aws/serverless/aws_serverless_migratingtoserverless.php": {
      "VID": "_PF6SYHq2hR"
    },
    "aws/serverless/aws_serverless_awsfargateandawslambdaforserverlesscompute.php": {
      "VID": "IkA5qFdlGrO"
    },
    "aws/serverless/aws_serverless_matchyourdatastorestothebusinessneeds.php": {
      "VID": "UW_kn045pHN"
    },
    "aws/serverless/aws_serverless_amazonsnsfilteringandnestedserverlessapplications.php": {
      "VID": "uFezJTgrY62"
    },
    "aws/serverless/aws_serverless_serverlessitautomation.php": {
      "VID": "vCu6EFzISfy"
    },
    "aws/serverless/aws_serverless_serverlesswebandmobileapplications.php": {
      "VID": "7mv7dIQeMKp"
    },
    "aws/serverless/aws_serverless_thinkingserverlessatscale.php": {
      "VID": "SRWZLq0xajs"
    },
    "aws/serverless/aws_serverless_concurrency.php": {
      "VID": "LKaTjlrRe2u"
    },
    "aws/serverless/aws_serverless_scallingconsiderationforapigateway.php": {
      "VID": "5HRpCO8uFn_"
    },
    "aws/serverless/aws_serverless_scallingconsiderationforamazonsqs.php": {
      "VID": "6SehqDkRzTb"
    },
    "aws/serverless/aws_serverless_scallingconsiderationforlambda.php": {
      "VID": "BFRWqvSQ3P9"
    },
    "aws/serverless/aws_serverless_scallingserverlessdatabases.php": {
      "VID": "vM2fTIKNb4_"
    },
    "aws/serverless/aws_serverless_serverlessscalingwithtraditionalrdb.php": {
      "VID": "jxhMCEnyF3O"
    },
    "aws/serverless/aws_serverless_scallingconsiderationsforstepfunctionsandamazonsns.php": {
      "VID": "7WaXgNTeUYl"
    },
    "aws/serverless/aws_serverless_scallingconsiderationsforkinesisdatastream.php": {
      "VID": "cu2S6DIOBWH"
    },
    "aws/serverless/aws_serverless_testingforpeakload.php": {
      "VID": "LDdVWKjnpJH"
    },
    "aws/serverless/aws_serverless_securingserverlessarchitectures.php": {
      "VID": "B4inWDh-NrI"
    },
    "aws/serverless/aws_serverless_protectyourdataintransitandatrest.php": {
      "VID": "5-j9nTKvxqM"
    },
    "aws/serverless/aws_serverless_monitoringserverlessapplications.php": {
      "VID": "2f9WxQOgZ50"
    },
    "aws/serverless/aws_serverless_awsxray.php": {
      "VID": "nSroK_5OczL"
    },
    "aws/serverless/aws_serverless_managingserverlessdeployment.php": {
      "VID": "HiM5LDWZCS1"
    },
    "aws/serverless/aws_serverless_journeyofaserverlessdeveloper.php": {
      "VID": "ol6WRhknId1"
    },
    "aws/serverless/aws_serverless_sharingconfigurationdatainaserverlessenvironment.php": {
      "VID": "XpiLOy4k9b6"
    },
    "aws/serverless/aws_serverless_deploymentstrategies.php": {
      "VID": "tTFzMAJb5oY"
    },
    "aws/serverless/aws_serverless_automatingyourdeploymentpipeline.php": {
      "VID": "WM8lk4nsWcv"
    },
    "aws/serverless/aws_serverless_lambdapowertuning.php": {
      "VID": "MkfUbFMolQL"
    },
    "aws/serverless/aws_serverless_lambdaexecutionenvirontmentreuse.php": {
      "VID": "9KM2iRsAhZI"
    },
    "aws/serverless/aws_serverless_awssamdeployment.php": {
      "VID": "Xu1iqBZE8CR"
    },
    "aws/serverless/aws_serverless_wrapupandgoforth.php": {
      "VID": "Z2JxBAC6zu9"
    },
    "aws/serverless/aws_serverless_awsxraydemo.php": {
      "VID": "JU3TGLoSM6m"
    }
  };

  var currentPath = window.location.pathname.replace(/^\//, "");

  if (mapping.hasOwnProperty(currentPath)) {
    var vid = mapping[currentPath].VID;

    // --- LA SEULE CONFIGURATION QUI FONCTIONNE SUR CE TYPE DE TEMPLATE ---
    // Nous for�ons la playlist globale � �tre uniquement la vid�o actuelle.
    // Cela neutralise les recommandations "Discovery" de Viously.
    window.viously_params = window.viously_params || {};
    window.viously_params.playlist = [vid];

    // Construction HTML
    // On ajoute data-playlist avec uniquement l'ID de la vid�o en cours.
    var playerHtml = '<div class="vsly-player" ' +
      'id="' + vid + '" ' +
      'data-template="PVKlzNJSOjifd" ' +
      'style="background:#ddd;font-size:0;position:relative;overflow:hidden;width:100%;padding-top:56.25%;"></div>';

    var targetElement = document.getElementById('snhb-w3schools_video-0');
    if (targetElement) {
      targetElement.outerHTML = playerHtml;
    }
  }

  // Chargement du SDK
  if (!document.getElementById('xieg6Sie')) {
    var script = document.createElement('script');
    script.async = true;
    script.id = 'xieg6Sie';
    script.src = 'https://cdn.viously.com/js/sdk/boot.js';
    document.body.appendChild(script);
  }
})(); } catch (e) { window.flashbid.trackInjectionError(e, 'viously-script') }</script><style>@media screen and (min-width: 0px) and (max-width: 1023px) {
  #sidebar {
    display: none !important;
  }
}

@media screen and (min-width:1024px) {
  #sidebar {
    width: 244px;
    height: 100%;
    background-color: #FFF;
    right: 10px;
 /* Added to align to the top */
    position: fixed;
    padding: 4px;
    box-sizing: border-box;
 /* Ensures padding is included in the width */
    ;
  }

  div[data-actirise="true"]:has(div[data-hbdbrk-name="aside-desktop"]) {
    justify-content: flex-start !important;
  }

  body.darktheme #sidebar {
    background-color: #1d2a35 !important;
  }
}</style><style>  div[data-actirise="true"]:has(div[data-hbdbrk-name="aside-desktop"]) {
    justify-content: flex-start !important;
  }</style><style>div[data-actirise="true"] .loader-grow,
div[data-actirise="true"] .head {
  display: none !important;
}</style><style>@media screen and (min-width:1024px) {
.trytopnav {
  top: 0 !important;
}

#container {
  top: 44px !important;
}

#tryitLeaderboard {
  display: none !important;
}}</style><style>div[data-hbdbrk-slideup] .close {
  opacity: 0.5;
  text-shadow: 0 0 6px #000;
  background-color: #000;
  top: 0;
  
}</style><style type="text/css" id="vsly-append-players-css">.viously{clear:both;-webkit-box-sizing:border-box;box-sizing:border-box;height:0;width:100%;padding-bottom:56.25%;line-height:0;position:relative;overflow:hidden}.viously .bliink-adunit{display:none!important}.vsly-format-portrait{width:31.640625%;margin:0 34.1796875%}.vsly-format-portrait.carousel-desktop{width:auto;margin:auto}.vsly-format-square{width:56.25%;margin:0 21.875%}.vsly-format-square.carousel-desktop{width:auto;margin:auto}.viously,.viously-has-ui .vsly-pip-image,.viously-iframe,.viously-ui-container{border-radius:4px}body .vsly-placeholder{background:none!important;overflow:unset!important}.vsly-placeholder .viously,.vsly-placeholder .viously-has-ui{height:100%!important;padding-bottom:unset!important;position:absolute!important;top:0;left:0}.viously-has-ui{padding-bottom:calc(56.25% + 24px)!important}.viously.vsly-invisible-placement{margin:0!important;padding:0!important}.viously-ui-container{z-index:3;width:100%;height:100%;margin:0!important;position:absolute;top:0;left:0}.viously-iframe{z-index:4!important;width:100%!important;height:100%!important;margin:0!important;padding:0!important;position:relative!important}.viously-sticked{z-index:2147483648;-webkit-box-sizing:border-box;box-sizing:border-box;top:auto;left:auto;-webkit-box-shadow:4px 4px 10px rgba(0,0,0,.4),-2px -2px 6px rgba(255,255,255,.2);box-shadow:4px 4px 10px rgba(0,0,0,.4),-2px -2px 6px rgba(255,255,255,.2)}.viously-cmp-is-shown .viously-sticked{z-index:1000!important}.viously-sticked-bottom-left,.viously-sticked-bottom-right,.viously-sticked-top-left,.viously-sticked-top-right{position:fixed!important}.viously-sticked-top-left~.vsly-pip-icon svg{-webkit-transform:scale(-1);transform:scale(-1)}.viously-sticked-top-right~.vsly-pip-icon svg{-webkit-transform:scaleY(-1);transform:scaleY(-1)}.viously-sticked-bottom-left~.vsly-pip-icon svg{-webkit-transform:scaleX(-1);transform:scaleX(-1)}.vsly-pip-image{-webkit-filter:contrast(.5) brightness(.75);filter:contrast(.5) brightness(.75);z-index:1;background-size:contain;background-color:#000;background-repeat:no-repeat;background-position:50%;width:100%;height:100%;display:none;position:absolute;top:0;left:0;-webkit-box-shadow:inset 0 0 40px rgba(0,0,0,.6),inset 0 0 20px rgba(255,255,255,.15),inset 0 10px 30px rgba(0,0,0,.5),inset 0 -10px 30px rgba(0,0,0,.4);box-shadow:inset 0 0 40px rgba(0,0,0,.6),inset 0 0 20px rgba(255,255,255,.15),inset 0 10px 30px rgba(0,0,0,.5),inset 0 -10px 30px rgba(0,0,0,.4)}.vsly-pip-image.vsly-pip-portrait{background-size:cover}.viously-has-ui .vsly-pip-image{height:calc(100% - 24px);top:24px}.viously-sticked+.vsly-pip-image{display:block}.vsly-pip-icon{z-index:2;color:#fff;height:0;width:100%;position:absolute;top:calc(50% - 32px)}.vsly-pip-icon svg{fill:currentcolor;-webkit-filter:drop-shadow(3px 3px 5px grey);filter:drop-shadow(3px 3px 5px grey);width:64px;margin:auto;display:block;overflow:hidden}.viously-has-ui .vsly-pip-icon{margin-top:24px}@media (min-width:560px){.viously-sticked-bottom-left,.viously-sticked-top-left{left:14px}.viously-sticked-bottom-right,.viously-sticked-top-right{right:14px}.viously-sticked-top-left,.viously-sticked-top-right{top:14px}.viously-sticked-bottom-left,.viously-sticked-bottom-right{bottom:14px}}@media (max-width:560px){.viously-sticked-mini-panoramic,.viously-sticked-panoramic{width:100%;position:fixed;top:0;left:0;right:0}.viously-sticked-panoramic{height:56.25vw}.viously-sticked-mini-panoramic{height:144px}.viously-has-ui .viously-sticked-panoramic{height:calc(56.25vw + 24px)}.viously-has-ui .viously-sticked-mini-panoramic{height:168px}.viously-sticked-top-left,.viously-sticked-top-right{top:5px}.viously-sticked-bottom-left,.viously-sticked-bottom-right{bottom:5px}}@media (max-width:560px)and (min-width:356px){.viously-sticked-bottom-left,.viously-sticked-top-left{left:5px}.viously-sticked-bottom-right,.viously-sticked-top-right{right:5px}}@media (max-width:356px){.viously-sticked-bottom-left,.viously-sticked-top-left{left:0}.viously-sticked-bottom-right,.viously-sticked-top-right{right:0}}@media (max-width:300px){.viously-sticked-bottom-left,.viously-sticked-bottom-right,.viously-sticked-top-left,.viously-sticked-top-right{width:100%}}#unstick-button{text-align:center;cursor:wait;margin-top:-8px;padding:3px;font-size:8px;font-family:Verdana,sans-serif;display:none;position:absolute;top:0;left:0}#unstick-button #unstick-button-content{opacity:.5;color:#767a7f;-webkit-box-sizing:content-box;box-sizing:content-box;background:#e2e6eb;border-radius:50%;border:1px solid #767a7f;width:18px;height:18px;line-height:16px}.viously-sticked #unstick-button.can-unstick,.viously-sticked #unstick-button.show-unstick-button{display:block}#unstick-button.can-unstick{cursor:pointer;font-size:16px}#unstick-button.can-unstick:hover #unstick-button-content{opacity:1;background:#eee;-webkit-box-shadow:0 0 2px #ccc;box-shadow:0 0 2px #ccc}.viously-sticked-bottom-right #unstick-button,.viously-sticked-top-right #unstick-button{left:-35px;top:5px}.viously-has-ui .viously-sticked-bottom-right #unstick-button,.viously-has-ui .viously-sticked-top-right #unstick-button{top:10px}.viously-sticked-bottom-left #unstick-button,.viously-sticked-top-left #unstick-button{left:unset;right:-35px;top:5px}.viously-has-ui .viously-sticked-bottom-left #unstick-button,.viously-has-ui .viously-sticked-top-left #unstick-button{top:10px}.viously-sticked-mini-panoramic #unstick-button,.viously-sticked-mini-panoramic-top #unstick-button,.viously-sticked-panoramic #unstick-button,.viously-sticked-panoramic-top #unstick-button{top:unset;left:unset;bottom:-35px;right:0}.viously-sticked-mini-panoramic-bottom #unstick-button,.viously-sticked-panoramic-bottom #unstick-button{top:-35px;left:unset;bottom:unset;right:0}@media (min-width: 560px) {.viously-sticked-bottom-left,.viously-sticked-bottom-right,.viously-sticked-top-left,.viously-sticked-top-right {width:256px !important;height:144px !important;}.viously-has-ui .viously-sticked-bottom-left,.viously-has-ui .viously-sticked-bottom-right,.viously-has-ui .viously-sticked-top-left,.viously-has-ui .viously-sticked-top-right {height:168px !important;}}@media (max-width: 560px) and (min-width: 300px) {.viously-sticked-bottom-left,.viously-sticked-bottom-right,.viously-sticked-top-left,.viously-sticked-top-right {width:256px !important;height:144px !important;}.viously-has-ui .viously-sticked-bottom-left,.viously-has-ui .viously-sticked-bottom-right,.viously-has-ui .viously-sticked-top-left,.viously-has-ui .viously-sticked-top-right {height:168px !important;}}@media (max-width: 300px) {.viously-sticked-top-left,.viously-sticked-bottom-left,.viously-sticked-top-right,.viously-sticked-bottom-right {height: calc(100vw*0.5625);}.viously-has-ui .viously-sticked-bottom-left,.viously-has-ui .viously-sticked-bottom-right,.viously-has-ui .viously-sticked-top-left,.viously-has-ui .viously-sticked-top-right {height:calc(100vw*0.5625 + 24px);}}</style></head>
<body>
<!-- Google Tag Manager (noscript) -->
<noscript><iframe src="https://www.googletagmanager.com/ns.html?id=GTM-KTCFC3S"
height="0" width="0" style="display:none;visibility:hidden"></iframe></noscript>
<!-- End Google Tag Manager (noscript) -->

<div id="tryitLeaderboard"><div data-hbdbrk-parent="true" data-actirise="true" class="collapse nomargin" style="min-height: 0px !important;"><div data-hbdbrk="643b1e30-a2fe-5e06-acf8-9c3faa8f8da8" data-hbdbrk-name="top-page" id="id-643b1e30-a2fe-5e06-acf8-9c3faa8f8da8-0"></div></div>
<div id="div-gpt-ad-1428407818244-0"></div></div>

<div class="trytopnav">
<div class="w3-bar" style="overflow:auto">
  <a id="tryhome" href="https://www.w3schools.com/" target="_blank" title="&#1043;&#1083;&#1072;&#1074;&#1085;&#1072;&#1103; &#1089;&#1090;&#1088;&#1072;&#1085;&#1080;&#1094;&#1072; w3schools.com" class="w3-button w3-bar-item topnav-icons fa fa-home ga-tryit" style="margin-top:-2px;"></a>
  <a href="javascript:void(0);" onclick="openMenu()" id="menuButton" title="&#1054;&#1090;&#1082;&#1088;&#1099;&#1090;&#1100; &#1084;&#1077;&#1085;&#1102;" class="w3-dropdown-click w3-button w3-bar-item topnav-icons fa fa-menu ga-tryit" style="margin-top:-2px;"></a>

  <a href="javascript:void(0);" onclick="spaceIt.showDialog()" title="&#1057;&#1086;&#1093;&#1088;&#1072;&#1085;&#1080;&#1090;&#1100; &#1082;&#1086;&#1076;" class="w3-button w3-bar-item topnav-icons fa fa-save ga-tryit" style="margin-top:-2px;"></a>

  <a href="javascript:void(0);" onclick="restack(currentStack)" title="&#1048;&#1079;&#1084;&#1077;&#1085;&#1080;&#1090;&#1100; &#1086;&#1088;&#1080;&#1077;&#1085;&#1090;&#1072;&#1094;&#1080;&#1102;" class="w3-button w3-bar-item w3-hide-small topnav-icons fa fa-rotate ga-tryit" style="margin-top:-2px;"></a>
  <a href="javascript:void(0);" onclick="retheme()" title="&#1048;&#1079;&#1084;&#1077;&#1085;&#1080;&#1090;&#1100; &#1090;&#1077;&#1084;&#1091;" class="w3-button w3-bar-item topnav-icons fa fa-adjust ga-tryit" style="margin-top:-2px;"></a>

  <button id="runbtn" class="w3-button w3-bar-item w3-hover-white w3-hover-text-green ga-tryit" onclick="submitTryit(1);uic_prov_run();"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1047;&#1072;&#1087;&#1091;&#1089;&#1082; &#10095;</font></font></button>

  <a id="getwebsitebtn" class="w3-button w3-bar-item w3-hover-white w3-hover-text-green w3-hide-small ga-tryit" href="https://www.w3schools.com/spaces/" target="_blank"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1057;&#1086;&#1079;&#1076;&#1072;&#1081;&#1090;&#1077; &#1089;&#1074;&#1086;&#1081; </font></font><span class="w3-hide-medium"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1089;&#1086;&#1073;&#1089;&#1090;&#1074;&#1077;&#1085;&#1085;&#1099;&#1081;</font></font></span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;"> &#1074;&#1077;&#1073;-&#1089;&#1072;&#1081;&#1090;</font></font></a>
  <!--<span class="w3-right w3-hide-small xxw3-hide-medium" style="padding:8px 8px 8px 8px;display:block"></span>-->
  <span class="w3-right w3-hide-small" style="padding:8px 16px 8px 0;display:block;float:right;font-size:16px;margin-top:4px"><span id="framesize"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1056;&#1072;&#1079;&#1084;&#1077;&#1088; &#1088;&#1077;&#1079;&#1091;&#1083;&#1100;&#1090;&#1072;&#1090;&#1072;: </font></font><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">620 x 675</font></font></span></span></span>
</div>

<div class="ws-langtab-wrap" style="left: 552px;"><button type="button" class="ws-langtab ga-tryit ga-tryit-langtab" aria-haspopup="true" aria-expanded="false" aria-controls="ws-langmenu" title="&#1071;&#1079;&#1099;&#1082;: HTML" aria-label="&#1071;&#1079;&#1099;&#1082;: HTML. &#1042;&#1099;&#1073;&#1077;&#1088;&#1080;&#1090;&#1077; &#1076;&#1088;&#1091;&#1075;&#1086;&#1081; &#1103;&#1079;&#1099;&#1082;."><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#E34F26" viewBox="0 0 24 24"><path d="M1.5 0h21l-1.91 21.563L11.977 24l-8.564-2.438L1.5 0zm7.031 9.75l-.232-2.718 10.059.003.23-2.622L5.412 4.41l.698 8.01h9.126l-.326 3.426-2.91.804-2.955-.81-.188-2.11H6.248l.33 4.171L12 19.351l5.379-1.443.744-8.157H8.531z"></path></svg><i class="fa fa-caret-down ws-langtab-caret" aria-hidden="true"></i></button></div></div>

<div id="shield" style="display: none;"></div>

<a href="javascript:void(0)" id="dragbar" style="width: 5px; top: 44px; left: 630.4px; height: 674.6px; cursor: col-resize;"></a>
<div id="container" class=" ">
  <div id="navbarDropMenu" class="w3-dropdown-content w3-bar-block w3-border" style="z-index:5">
    <!--<span onclick="openMenu()" class="w3-button w3-display-topright w3-transparent ws-hover-black" title="Close Menu" style="font-weight:bold;padding-top:10px;padding-bottom:11px;">&times;</span>-->
    <div class="w3-bar-block">
      
      <a class="w3-bar-item w3-button ga-tryit" href="javascript:void(0);" title="&#1047;&#1072;&#1087;&#1091;&#1089;&#1090;&#1080;&#1090;&#1100; &#1082;&#1086;&#1076;" onclick="openMenu();submitTryit(1);uic_prov_run();"><span style="display:inline-block;font-size:26px;margin-left:15px;margin-right:22px"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#10095;</font></font></span><span style="position:relative;top:-4px;left:2px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1047;&#1072;&#1087;&#1091;&#1089;&#1090;&#1080;&#1090;&#1100; &#1082;&#1086;&#1076;</font></font><span style="float:right;font-size:10px;color:#333;margin-top:18px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Ctrl+Alt+R</font></font></span></span></a>
      
        <a class="w3-bar-item w3-button ga-tryit" href="javascript:void(0);" title="&#1057;&#1086;&#1093;&#1088;&#1072;&#1085;&#1080;&#1090;&#1100;" onclick="openMenu();spaceIt.showDialog()"><i class="fa fa-save" style="font-size:26px;margin-right:10px;"></i><span style="position:relative;top:-4px;left:2px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1057;&#1086;&#1093;&#1088;&#1072;&#1085;&#1080;&#1090;&#1100; &#1082;&#1086;&#1076;  </font></font><span style="float:right;font-size:10px;color:#333;margin-top:18px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Ctrl+Alt+A</font></font></span></span></a>
      
      <a class="w3-bar-item w3-button ga-tryit" href="javascript:void(0);" title="&#1048;&#1079;&#1084;&#1077;&#1085;&#1080;&#1090;&#1100; &#1086;&#1088;&#1080;&#1077;&#1085;&#1090;&#1072;&#1094;&#1080;&#1102;" onclick="openMenu();restack(currentStack)"><i class="fa fa-rotate" style="font-size:26px;margin-left:-4px;margin-right:8px"></i><span style="position:relative;top:-4px;left:2px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1048;&#1079;&#1084;&#1077;&#1085;&#1080;&#1090;&#1100; &#1086;&#1088;&#1080;&#1077;&#1085;&#1090;&#1072;&#1094;&#1080;&#1102;  </font></font><span style="float:right;font-size:10px;color:#333;margin-top:18px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Ctrl+Alt+O</font></font></span></span></a>
      <a class="w3-bar-item w3-button ga-tryit" href="javascript:void(0);" title="&#1048;&#1079;&#1084;&#1077;&#1085;&#1080;&#1090;&#1100; &#1090;&#1077;&#1084;&#1091;" onclick="openMenu();retheme()"><i class="fa fa-adjust" style="font-size:26px;margin-right:8px"></i><span style="position:relative;top:-4px;left:2px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1048;&#1079;&#1084;&#1077;&#1085;&#1080;&#1090;&#1100; &#1090;&#1077;&#1084;&#1091;  </font></font><span style="float:right;font-size:10px;color:#333;margin-top:18px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Ctrl+Alt+D</font></font></span></span></a>
      <a id="langMenuItem" class="w3-bar-item w3-button ga-tryit ga-tryit-langrow" style="display:none" href="javascript:void(0);" title="&#1048;&#1079;&#1084;&#1077;&#1085;&#1080;&#1090;&#1100; &#1103;&#1079;&#1099;&#1082;" aria-haspopup="true" aria-expanded="false" onclick="w3TryitLangOpen();"><span id="langMenuItemIcon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#E34F26" viewBox="0 0 24 24"><path d="M1.5 0h21l-1.91 21.563L11.977 24l-8.564-2.438L1.5 0zm7.031 9.75l-.232-2.718 10.059.003.23-2.622L5.412 4.41l.698 8.01h9.126l-.326 3.426-2.91.804-2.955-.81-.188-2.11H6.248l.33 4.171L12 19.351l5.379-1.443.744-8.157H8.531z"></path></svg></span><span id="langMenuItemLabel"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1071;&#1079;&#1099;&#1082;: HTML</font></font></span></a>
      <a class="w3-bar-item w3-button ga-tryit" style="height: 62px;padding-top: 18px;" href="https://spaces.w3schools.com/" target="_blank" title="&#1055;&#1077;&#1088;&#1077;&#1081;&#1090;&#1080; &#1074; &#1055;&#1088;&#1086;&#1089;&#1090;&#1088;&#1072;&#1085;&#1089;&#1090;&#1074;&#1072;"><img style="margin-left:9px;margin-right:15px;margin-bottom: 8px;" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/spaces-icon-tryit.svg" loading="lazy"><span style="position:relative;top:-4px;left:2px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1055;&#1077;&#1088;&#1077;&#1081;&#1090;&#1080; &#1074; &#1055;&#1088;&#1086;&#1089;&#1090;&#1088;&#1072;&#1085;&#1089;&#1090;&#1074;&#1072;</font></font><span style="float:right;font-size:10px;color:#333;margin-top:8px;"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Ctrl+Alt+P</font></font></span></span></a>    
    </div>
    <footer class="w3-container w3-small ws-grey">
      <p>
        <a style="display:inline;padding:0;" href="https://www.w3schools.com/about/about_privacy.asp" target="_blank" onclick="openMenu();" class="w3-hover-none ws-hover-text-green ga-tryit"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1055;&#1086;&#1083;&#1080;&#1090;&#1080;&#1082;&#1072; &#1082;&#1086;&#1085;&#1092;&#1080;&#1076;&#1077;&#1085;&#1094;&#1080;&#1072;&#1083;&#1100;&#1085;&#1086;&#1089;&#1090;&#1080;</font></font></a><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;"> &#1080; 
         </font></font><a style="display:inline;padding:0;" href="https://www.w3schools.com/about/about_copyright.asp" target="_blank" onclick="openMenu();" class="w3-hover-none ws-hover-text-green ga-tryit"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1072;&#1074;&#1090;&#1086;&#1088;&#1089;&#1082;&#1080;&#1077; &#1087;&#1088;&#1072;&#1074;&#1072; 1999-2026 &#1075;&#1075;.</font></font></a>
      </p>
    </footer>
  </div>
  <div id="menuOverlay" class="w3-overlay w3-transparent" style="cursor:pointer;z-index:4"></div>
  <div id="textareacontainer" class=" " style="height: 100%; width: 50%;">
    <div id="textarea" class=" ">
      <div id="textareawrapper">
        
            <textarea autocomplete="off" id="textareaCode" wrap="logical" spellcheck="false" style="display: none;">&lt;!DOCTYPE html&gt;
&lt;html&gt;
&lt;head&gt;
&lt;style&gt;
body {
  background-image: url('example_img_girl.jpg');
}
&lt;/style&gt;
&lt;/head&gt;
&lt;body&gt;

&lt;h2&gt;Background Repeat&lt;/h2&gt;

&lt;p&gt;By default, the background image will repeat itself if it is smaller than the element where it is specified, in this case the body element.&lt;/p&gt;

&lt;/body&gt;
&lt;/html&gt;

</textarea><div class="CodeMirror cm-s-default CodeMirror-wrap"><div style="overflow: hidden; position: relative; width: 3px; height: 0px; top: 648.8px; left: 8px;"><textarea autocorrect="off" autocapitalize="off" spellcheck="false" style="position: absolute; bottom: -1em; padding: 0px; width: 1000px; height: 1em; outline: none;" tabindex="0"></textarea></div><div class="CodeMirror-vscrollbar" cm-not-content="true" style="display: block; bottom: 0px;"><div style="min-width: 1px; height: 7444px;"></div></div><div class="CodeMirror-hscrollbar" cm-not-content="true"><div style="height: 100%; min-height: 1px; width: 0px;"></div></div><div class="CodeMirror-scrollbar-filler" cm-not-content="true"></div><div class="CodeMirror-gutter-filler" cm-not-content="true"></div><div class="CodeMirror-scroll" tabindex="-1"><div class="CodeMirror-sizer" style="margin-left: 0px; margin-bottom: -15px; border-right-width: 15px; min-height: 7435px; padding-right: 15px; padding-bottom: 0px;"><div style="position: relative; top: 6494.4px;"><div class="CodeMirror-lines"><div style="position: relative; outline: none;"><div class="CodeMirror-measure"></div><div class="CodeMirror-measure"></div><div style="position: relative; z-index: 1;"></div><div class="CodeMirror-cursors" style="visibility: hidden;"><div class="CodeMirror-cursor" style="left: 4px; top: 915.2px; height: 17.6px;">&nbsp;</div></div><div class="CodeMirror-code" style=""><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">isDown </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;">false </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">drums.stopHoldGroove </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">) </font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">;</font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">}</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span cm-text=""><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">window.addEventListener </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">' </font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;">touchstart' </font></span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">e </font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">&gt; </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">handleStart </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.touches </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">[ </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">] </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">.clientX </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.touches </font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">[ </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">0 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">] </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">.clientY </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">, </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">{ </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">passive </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">: </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">true </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">} </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">window.addEventListener </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;">' </font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;">touchmove' </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">e &nbsp; </font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">&gt; </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">handleMove </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.touches </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">[ </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">] </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">.clientX </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.touches </font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">[ </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">0 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">] </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">.clientY </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">, </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">{ </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">passive </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">: </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">true </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">} </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">window.addEventListener </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;">'touchend </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">' </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, &nbsp;  </font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">handleEnd </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">) </font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">;</font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">window.addEventListener </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;">'touchcancel </font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">' </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">handleEnd </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">;</font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span cm-text=""><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">window.addEventListener </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">' </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">mousedown </font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;">' </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, &nbsp; </font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;">e </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">&gt; </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">handleStart </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.clientX </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.clientY </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">window.addEventListener </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">' </font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;">mousemove </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">' </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">e &nbsp; </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;">&gt; </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">handleMove </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.clientX </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.clientY </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">window.addEventListener </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;">'mouseup </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">' </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, &nbsp; &nbsp; </font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">handleEnd </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">;</font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span cm-text=""><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">window.addEventListener </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;">'deviceorientation </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">' </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;">e </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&gt; </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">{</font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-string"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-keyword"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">if </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">( </font></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">e.gamma </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">! </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">== </font></span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;">null </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">&amp;&amp; </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.beta </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">! </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">== </font></span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;">null </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">{</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp; &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">tilt.tx </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">Math.max </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">-1 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">Math.min </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">1 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.gamma </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">/ </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">35 </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp; &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">tilt.ty </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">= </font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Math.max </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">-1 </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">Math.min </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">1 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">e.beta </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">- </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">45 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">/ </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">35 </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">  }</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">}, </font></font></span><span class="cm-m-javascript cm-atom"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1080;&#1089;&#1090;&#1080;&#1085;&#1085;&#1099;&#1081; </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">);</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span cm-text=""><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-keyword"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">let </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;">start </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">performance.now </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-keyword"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1092;&#1091;&#1085;&#1082;&#1094;&#1080;&#1103; </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;">loop </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;">now </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) {</font></span></font><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-keyword"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">const </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;">t </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">now </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">- </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">start </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">* </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0.001 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-def"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span cm-text=""><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">touch.x </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">+ </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">touch.tx </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">- </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">touch.x </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">* </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0.14 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">touch.y </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">+ </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">touch.ty </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">- </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">touch.y </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">* </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0.14 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">tilt.x </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">+ </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">tilt.tx </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">- </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">tilt.x </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">* </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0.08 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">tilt.y </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">+ </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">= </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">tilt.ty </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">- </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">tilt.y </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">* </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0.08 </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1080;&#1084;&#1087;&#1091;&#1083;&#1100;&#1089; </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">*= </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0,90 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"> &nbsp; </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">hold </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">+= </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">(( </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">isDown </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">? </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">1.0 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">: </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0.0 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">- </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">hold </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;">* </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0.12 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"> &nbsp; &nbsp;</span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-operator"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"> </span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span cm-text=""><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">gl.uniform2f </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">uRes </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">canvas.width </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">canvas.height </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">gl.uniform1f </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">uTime </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">t </font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable-2"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">gl.uniform2f </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">uTouch </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">touch.x </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">touch.y </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">gl.uniform1f </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">uPulse </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">pulse </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1075;&#1083; </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">. </font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1091;&#1085;&#1080;&#1092;&#1086;&#1088;&#1084;&#1072;1f </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">( </font></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">uHold </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">, </font></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1091;&#1076;&#1077;&#1088;&#1078;&#1080;&#1074;&#1072;&#1090;&#1100; </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">);</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">gl.uniform2f </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">uTilt </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">tilt.x </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">tilt.y </font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span cm-text=""><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">gl.drawArrays </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">( </font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">gl.TRIANGLE_STRIP </font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">0 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">, </font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;">4 </font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">) </font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;">;</font></span></font><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><font dir="auto" style="vertical-align: inherit;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></span></font><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-property"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript cm-number"><font dir="auto" style="vertical-align: inherit;"></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"> &nbsp;</span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">requestAnimationFrame </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">( </font></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">loop </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">);</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">}</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">requestAnimationFrame </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">( </font></font></span><span class="cm-m-javascript cm-variable"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">loop </font></font></span><span class="cm-m-javascript"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">);</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-xml cm-tag cm-bracket"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&lt;/script&gt;</font></font></span><span class="cm-m-xml cm-tag"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-xml cm-tag cm-bracket"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-xml cm-tag cm-bracket"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&lt;/body&gt;</font></font></span><span class="cm-m-xml cm-tag"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-xml cm-tag cm-bracket"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span class="cm-m-xml cm-tag cm-bracket"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&lt;/html&gt;</font></font></span><span class="cm-m-xml cm-tag"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span><span class="cm-m-xml cm-tag cm-bracket"><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span cm-text=""><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre><pre class=" CodeMirror-line "><span style="padding-right: 0.1px;"><span cm-text=""><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#8203;</font></font></span></span></pre></div></div></div></div></div><div style="position: absolute; height: 15px; width: 1px; border-bottom: 0px solid transparent; top: 7435px;"></div><div class="CodeMirror-gutters" style="display: none; height: 7450px;"></div></div></div>
            <form id="codeForm" autocomplete="off" style="margin:0px;display:none;">
              <input type="hidden" name="code" id="code">
            </form>
                  
       </div>
    </div>
  </div>
  <div id="iframecontainer" class=" " style="height: 100%; width: 50%;">
    <div id="iframe" class=" ">
      
      
      <div id="iframewrapper"><iframe frameborder="0" id="iframeResult" name="iframeResult" allowfullscreen="true" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/saved_resource.html"></iframe></div>
    </div>
  </div>
  
</div><div id="sidebar"><div id="_wNEb9jqd3oF" class="viously viously-has-ui"><div class="viously-ui-container"><iframe allowfullscreen="true" webkitallowfullscreen="true" mozallowfullscreen="true" frameborder="0" title="Python � &#1053;&#1072;&#1095;&#1072;&#1083;&#1086; &#1088;&#1072;&#1073;&#1086;&#1090;&#1099; � W3Schools.com" class="viously-iframe" id="viously_0" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/saved_resource(1).html"></iframe></div></div><div id="sidebar-ads"><div data-hbdbrk-parent="true" data-actirise="true" data-actirise-template="loader" style="min-height: 600px;"><div data-hbdbrk="ce63bb39-8e84-58f3-8dc5-82f4038cfa29" data-hbdbrk-name="aside-desktop" id="id-ce63bb39-8e84-58f3-8dc5-82f4038cfa29-0" style="transform: scale3d(1, 1, 1) !important; min-height: 600px;"></div></div></div></div>
<script>
submitTryit()
function submitTryit(n) {
  var textArr = [], tno = 0;
  
    if (window.editor) {
      window.editor.save();
    }
  
    var text = document.getElementById("textareaCode").value;
    textArr[0] = document.getElementById("textareaCode").value;
  
  var ifr = document.createElement("iframe");
  ifr.setAttribute("frameborder", "0");
  ifr.setAttribute("id", "iframeResult");
  ifr.setAttribute("name", "iframeResult");  

  ifr.setAttribute("allowfullscreen", "true");  

  document.getElementById("iframewrapper").innerHTML = "";
  document.getElementById("iframewrapper").appendChild(ifr);

  var ifrw = (ifr.contentWindow) ? ifr.contentWindow : (ifr.contentDocument.document) ? ifr.contentDocument.document : ifr.contentDocument;
  ifrw.document.open();
  
  ifrw.document.write(text);  
  ifrw.document.close();
  //23.02.2016: contentEditable is set to true, to fix text-selection (bug) in firefox.
  //(and back to false to prevent the content from being editable)
  //(To reproduce the error: Select text in the result window with, and without, the contentEditable statements below.)  
  if (ifrw.document.body && !ifrw.document.body.isContentEditable) {
    ifrw.document.body.contentEditable = true;
    ifrw.document.body.contentEditable = false;
  }
    
}

function hideSpinner() {
  document.getElementById("runloadercontainer").style.display = "none";
}
function displaySpinner() {
  var i, c, w, h, r, top;
  i = document.getElementById("iframeResult");
  w = w3_getStyleValue(i, "width");
  h = w3_getStyleValue(i, "height");
  c = document.getElementById("runloadercontainer");
  c.style.width = w;
  c.style.height = h;
  c.style.display = "block";
  w = Number(w.replace("px", "")) / 5;
  r = document.getElementById("runloader");
  r.style.width = w + "px";
  r.style.height = w + "px";
  h = w3_getStyleValue(r, "height");
  h = Number(h.replace("px", "")) / 2;
  top = w3_getStyleValue(c, "height");
  top = Number(top.replace("px", "")) / 2;
  top = top - h
  r.style.top = top + "px";
}

var currentStack=true;
if ((window.screen.availWidth <= 768 && window.innerHeight > window.innerWidth) || "" == " horizontal") {restack(true);}
function restack(horizontal) {
    var tc, ic, t, i, c, f, sv, sh, d, b, height, flt, width;
    tc = document.getElementById("textareacontainer");
    ic = document.getElementById("iframecontainer");
    t = document.getElementById("textarea");
    i = document.getElementById("iframe");
    c = document.getElementById("container");    
    sv = document.getElementById("stackV");
    sh = document.getElementById("stackH");
    b = document.getElementsByClassName("localhostoutercontainer");
    tc.className = tc.className.replace("horizontal", "");
    ic.className = ic.className.replace("horizontal", "");        
    t.className = t.className.replace("horizontal", "");        
    i.className = i.className.replace("horizontal", "");        
    c.className = c.className.replace("horizontal", "");                        
    if (b[0]) {b[0].className = b[0].className.replace("horizontal", "")};
    if (sv) {sv.className = sv.className.replace("horizontal", "")};
    if (sv) {sh.className = sh.className.replace("horizontal", "")};
    stack = "";
    if (horizontal) {
        tc.className = tc.className + " horizontal";
        ic.className = ic.className + " horizontal";        
        t.className = t.className + " horizontal";        
        i.className = i.className + " horizontal";                
        c.className = c.className + " horizontal";                
        if (sv) {sv.className = sv.className + " horizontal"};
        if (sv) {sh.className = sh.className + " horizontal"};
        if (b[0]) {b[0].className = b[0].className + " horizontal"};        
        stack = " horizontal";
        document.getElementById("textareacontainer").style.height = "50%";
        document.getElementById("iframecontainer").style.height = "50%";
        document.getElementById("textareacontainer").style.width = "100%";
        document.getElementById("iframecontainer").style.width = "100%";
        currentStack=false;
    } else {
        document.getElementById("textareacontainer").style.height = "100%";
        document.getElementById("iframecontainer").style.height = "100%";
        document.getElementById("textareacontainer").style.width = "50%";
        document.getElementById("iframecontainer").style.width = "50%";
        currentStack=true;        
    }
    fixDragBtn();
    showFrameSize();
      
}
function showFrameSize() {
  var t;
  var width, height;
  width = Number(w3_getStyleValue(document.getElementById("iframeResult"), "width").replace("px", "")).toFixed();
  height = Number(w3_getStyleValue(document.getElementById("iframeResult"), "height").replace("px", "")).toFixed();
  document.getElementById("framesize").innerHTML = "Result Size: <span>" + width + " x " + height + "</span>";
}
var dragging = false;
var stack;
var sidebarwidth = 0;
function fixDragBtn() {
  var textareawidth, leftpadding, dragleft, containertop, buttonwidth;
  var containertop = Number(w3_getStyleValue(document.getElementById("container"), "top").replace("px", ""));
  if (stack != " horizontal") {
    document.getElementById("dragbar").style.width = "5px";    
    textareasize = Number(w3_getStyleValue(document.getElementById("textareawrapper"), "width").replace("px", ""));
    leftpadding = Number(w3_getStyleValue(document.getElementById("textarea"), "padding-left").replace("px", ""));
    buttonwidth = Number(w3_getStyleValue(document.getElementById("dragbar"), "width").replace("px", ""));
    textareaheight = w3_getStyleValue(document.getElementById("textareawrapper"), "height");
    dragleft = textareasize + leftpadding + (leftpadding / 2) - (buttonwidth / 2);
    document.getElementById("dragbar").style.top = containertop + "px";
    document.getElementById("dragbar").style.left = dragleft + "px";
    document.getElementById("dragbar").style.height = textareaheight;
    document.getElementById("dragbar").style.cursor = "col-resize";
    
  } else {
    document.getElementById("dragbar").style.height = "5px";
    if (window.getComputedStyle) {
        textareawidth = window.getComputedStyle(document.getElementById("textareawrapper"),null).getPropertyValue("height");
        textareaheight = window.getComputedStyle(document.getElementById("textareawrapper"),null).getPropertyValue("width");
        leftpadding = window.getComputedStyle(document.getElementById("textarea"),null).getPropertyValue("padding-top");
        buttonwidth = window.getComputedStyle(document.getElementById("dragbar"),null).getPropertyValue("height");
    } else {
        dragleft = document.getElementById("textareawrapper").currentStyle["width"];
    }
    textareawidth = Number(textareawidth.replace("px", ""));
    leftpadding = Number(leftpadding .replace("px", ""));
    buttonwidth = Number(buttonwidth .replace("px", ""));
    dragleft = containertop + textareawidth + leftpadding + (leftpadding / 2);
    document.getElementById("dragbar").style.top = dragleft + "px";
    document.getElementById("dragbar").style.left = "5px";
    document.getElementById("dragbar").style.width = textareaheight;
    document.getElementById("dragbar").style.cursor = "row-resize";        
  }

  if (window.w3TryitLangSync) { w3TryitLangSync(); }
}
function dragstart(e) {
  e.preventDefault();
  dragging = true;
  var main = document.getElementById("iframecontainer");
}
function dragmove(e) {
  if (dragging) 
  {
    document.getElementById("shield").style.display = "block";        
    if (stack != " horizontal") {
      if (document.getElementById("sidebar")) {
        sidebarwidth = Number(w3_getStyleValue(document.getElementById("sidebar"), "width").replace("px", ""));
        if (!sidebarwidth) sidebarwidth = 0;
      }
      var percentage = (e.pageX / (window.innerWidth - (sidebarwidth + 15))) * 100;
      if (percentage > 5 && percentage < 98) {
        var mainPercentage = 100-percentage;
        document.getElementById("textareacontainer").style.width = percentage + "%";
        document.getElementById("iframecontainer").style.width = mainPercentage + "%";
        fixDragBtn();
      }
    } else {
      var containertop = Number(w3_getStyleValue(document.getElementById("container"), "top").replace("px", ""));
      var percentage = ((e.pageY - containertop + 20) / (window.innerHeight - containertop + 20)) * 100;
      if (percentage > 5 && percentage < 98) {
        var mainPercentage = 100-percentage;
        document.getElementById("textareacontainer").style.height = percentage + "%";
        document.getElementById("iframecontainer").style.height = mainPercentage + "%";
        fixDragBtn();
      }
    }
    showFrameSize();  
  
      
  }
}
function dragend() {
  document.getElementById("shield").style.display = "none";
  dragging = false;
  var vend = navigator.vendor;
  if (window.editor && vend.indexOf("Apple") == -1) {
      window.editor.refresh();
  }
}
if (window.addEventListener) {              
  document.getElementById("dragbar").addEventListener("mousedown", function(e) {dragstart(e);});
  document.getElementById("dragbar").addEventListener("touchstart", function(e) {dragstart(e);});
  window.addEventListener("mousemove", function(e) {dragmove(e);});
  window.addEventListener("touchmove", function(e) {dragmove(e);});
  window.addEventListener("mouseup", dragend);
  window.addEventListener("touchend", dragend);
  window.addEventListener("load", fixDragBtn);
  window.addEventListener("load", showFrameSize);
  window.addEventListener("load", addKeyboardShortcut);  
  
}

function addKeyboardShortcut() {
  window.addEventListener("keydown", addRunShortcut);
}

function addRunShortcut() {

  if (event.ctrlKey && event.altKey && (event.key == "r" || event.key == "R")) {
    document.getElementById("runbtn").click();
  }

  if (event.ctrlKey && event.altKey && (event.key == "o" || event.key == "O")) {
    restack(currentStack);
  }
  if (event.ctrlKey && event.altKey && (event.key == "d" || event.key == "D")) {
    retheme();
  }
  if (event.ctrlKey && event.altKey && (event.key == "a" || event.key == "A")) {
    spaceIt.showDialog();
  }
  if (event.ctrlKey && event.altKey && (event.key == "p" || event.key == "P")) {
    window.open("https://spaces.w3schools.com");
  }
}

function retheme() {
  var cc = document.body.className;
  if (cc.indexOf("darktheme") > -1) {
    document.body.className = cc.replace("darktheme", "");
    if (opener) {opener.document.body.className = cc.replace("darktheme", "");}
    localStorage.setItem("preferredmode", "light");
  } else {
    document.body.className += " darktheme";
    if (opener) {opener.document.body.className += " darktheme";}
    localStorage.setItem("preferredmode", "dark");
  }
}
(
function setThemeMode() {
  var x = localStorage.getItem("preferredmode");
  if (x == "dark") {
    document.body.className += " darktheme";
  }
})();
function colorcoding() {
  var ua = navigator.userAgent;
  //Opera Mini refreshes the page when trying to edit the textarea.
  if (ua && ua.toUpperCase().indexOf("OPERA MINI") > -1) { return false; }
  window.editor = CodeMirror.fromTextArea(document.getElementById("textareaCode"), {
  mode: "text/html",
  lineWrapping: true,
  smartIndent: false,
  htmlMode: true,
  autocorrect: false,      
  addModeClass: true,

    
    //mode: "text/html",
    //htmlMode: true,
    //lineWrapping: true,
    //smartIndent: false,
    //addModeClass: true
  
  });
//  window.editor.on("change", function () {window.editor.save();});
}

colorcoding();


function clickTab(x) {
  
  return false;
  
}
function w3_getStyleValue(elmnt,style) {
    if (window.getComputedStyle) {
        return window.getComputedStyle(elmnt,null).getPropertyValue(style);
    } else {
        return elmnt.currentStyle[style];
    }
}
function openMenu() {
    var x = document.getElementById("navbarDropMenu");
    var y = document.getElementById("menuOverlay");
    var z = document.getElementById("menuButton");
    if (z.className.indexOf("w3-text-gray") == -1) {
        z.className += " w3-text-gray";
    } else { 
        z.className = z.className.replace(" w3-text-gray", "");
    }
    if (z.className.indexOf("w3-gray") == -1) {
        z.className += " w3-gray";
    } else { 
        z.className = z.className.replace(" w3-gray", "");
    }
    if (x.className.indexOf("w3-show") == -1) {
        x.className += " w3-show";
    } else { 
        x.className = x.className.replace(" w3-show", "");
    }
    if (y.className.indexOf("w3-show") == -1) {
        y.className += " w3-show";
    } else { 
        y.className = y.className.replace(" w3-show", "");
    }

}
// When the user clicks anywhere outside of the modal, close it
window.onclick = function(event) {
    if (event.target == document.getElementById("menuOverlay")) {
        openMenu();
    }
}
function setCodewindowHeight() {
  var i;
  var txw = document.getElementById("textareawrapper");
  var txwh = w3_getStyleValue(txw,"height");
  
  var qwsa = document.getElementsByClassName("codewindow");
  for (i = 0; i < qwsa.length; i++) {
    qwsa[i].style.height = txwh;
    qwsa[i].style.setProperty("overflow", "auto", "important");
  }
}
function docReady(fn) {
  document.addEventListener("DOMContentLoaded", fn);
  if (document.readyState === "interactive" || document.readyState === "complete" ) {
    fn();
  }
}
w3TryitLangs.build({
  mount: document.getElementsByClassName("trytopnav")[0],
  track: document.getElementById("textareawrapper"),
  current: w3TryitLangs.keyForPage("HTML")
});
uic_prov_al();
</script><div class="ws-langmenu" id="ws-langmenu" role="menu" hidden=""><a class="ws-langmenu-item ga-tryit ga-tryit-lang-html ws-langmenu-current" role="menuitem" data-index="0" href="https://www.w3schools.com/html/tryit.asp?filename=tryhtml_default" target="_blank" rel="noopener" aria-current="true"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#E34F26" viewBox="0 0 24 24"><path d="M1.5 0h21l-1.91 21.563L11.977 24l-8.564-2.438L1.5 0zm7.031 9.75l-.232-2.718 10.059.003.23-2.622L5.412 4.41l.698 8.01h9.126l-.326 3.426-2.91.804-2.955-.81-.188-2.11H6.248l.33 4.171L12 19.351l5.379-1.443.744-8.157H8.531z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">HTML</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-css" role="menuitem" data-index="1" href="https://www.w3schools.com/css/tryit.asp?filename=trycss_default" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#1572B6" viewBox="0 0 24 24"><path d="M1.5 0h21l-1.91 21.563L11.977 24l-8.565-2.438L1.5 0zm17.09 4.413L5.41 4.41l.213 2.622 10.125.002-.255 2.716h-6.64l.24 2.573h6.182l-.366 3.523-2.91.804-2.956-.81-.188-2.11h-2.61l.29 3.855L12 19.288l5.373-1.53L18.59 4.414z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">CSS</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-javascript" role="menuitem" data-index="2" href="https://www.w3schools.com/js/tryit.asp?filename=tryjs_myfirst" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#F7DF1E" viewBox="0 0 448 512"><path d="M400 32H48C21.5 32 0 53.5 0 80v352c0 26.5 21.5 48 48 48h352c26.5 0 48-21.5 48-48V80c0-26.5-21.5-48-48-48zM243.8 381.4c0 43.6-25.6 63.5-62.9 63.5-33.7 0-53.2-17.4-63.2-38.5l34.3-20.7c6.6 11.7 12.6 21.6 27.1 21.6 13.8 0 22.6-5.4 22.6-26.5V237.7h42.1v143.7zm99.6 63.5c-39.1 0-64.4-18.6-76.7-43l34.3-19.8c9 14.7 20.8 25.6 41.5 25.6 17.4 0 28.6-8.7 28.6-20.8 0-14.4-11.4-19.5-30.7-28l-10.5-4.5c-30.4-12.9-50.5-29.2-50.5-63.5 0-31.6 24.1-55.6 61.6-55.6 26.8 0 46 9.3 59.8 33.7L368 290c-7.2-12.9-15-18-27.1-18-12.3 0-20.1 7.8-20.1 18 0 12.6 7.8 17.7 25.9 25.6l10.5 4.5c35.8 15.3 55.9 31 55.9 66.2 0 37.8-29.8 58.6-69.7 58.6z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">JavaScript</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-sql" role="menuitem" data-index="3" href="https://www.w3schools.com/sql/trysql.asp?filename=trysql_select_all" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#4169E1" viewBox="0 0 448 512"><path d="M448 73.143v45.714C448 159.143 347.667 192 224 192S0 159.143 0 118.857V73.143C0 32.857 100.333 0 224 0s224 32.857 224 73.143zM448 176v102.857C448 319.143 347.667 352 224 352S0 319.143 0 278.857V176c48.125 33.143 136.208 48.572 224 48.572S399.874 209.143 448 176zm0 160v102.857C448 479.143 347.667 512 224 512S0 479.143 0 438.857V336c48.125 33.143 136.208 48.572 224 48.572S399.874 369.143 448 336z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">SQL</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-python" role="menuitem" data-index="4" href="https://www.w3schools.com/python/trypython.asp?filename=demo_default" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" viewBox="0 0 32 32"><defs><lineargradient id="m4-tut-py-b" x1="0%" y1="0%" x2="100%" y2="100%"><stop offset="0%" stop-color="#387EB8"></stop><stop offset="100%" stop-color="#366994"></stop></lineargradient><lineargradient id="m4-tut-py-y" x1="0%" y1="0%" x2="100%" y2="100%"><stop offset="0%" stop-color="#FFE052"></stop><stop offset="100%" stop-color="#FFC331"></stop></lineargradient></defs><path d="M15.885 2.1c-7.1 0-6.651 3.07-6.651 3.07v3.19h6.752v1H6.545S2 8.8 2 16.005s4.013 6.912 4.013 6.912H8.33v-3.361s-.13-4.013 3.9-4.013h6.762s3.772.06 3.772-3.652V5.8s.572-3.712-6.842-3.712zm-3.732 2.137a1.214 1.214 0 1 1 0 2.428 1.214 1.214 0 0 1 0-2.428z" fill="url(#m4-tut-py-b)"></path><path d="M16.085 29.91c7.1 0 6.651-3.08 6.651-3.08v-3.18h-6.751v-1h9.47S30 23.158 30 15.995s-4.013-6.912-4.013-6.912H23.64v3.361s.13 4.013-3.9 4.013h-6.765S9.2 16.4 9.2 20.112v6.091s-.572 3.712 6.842 3.712zm3.732-2.147a1.214 1.214 0 1 1 0-2.428 1.214 1.214 0 0 1 0 2.428z" fill="url(#m4-tut-py-y)"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Python</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-java" role="menuitem" data-index="5" href="https://www.w3schools.com/java/tryjava.asp?filename=demo_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="32" height="40" viewBox="0 0 256 346"><path d="M82.554 267.473s-13.198 7.675 9.393 10.272c27.369 3.122 41.356 2.675 71.517-3.034 0 0 7.93 4.972 19.003 9.279-67.611 28.977-153.019-1.679-99.913-16.517M74.292 229.659s-14.803 10.958 7.805 13.296c29.236 3.016 52.324 3.263 92.276-4.43 0 0 5.526 5.602 14.215 8.666-81.747 23.904-172.842 1.885-114.296-17.532" fill="#5382A1"></path><path d="M143.942 165.515c16.66 19.18-4.377 36.44-4.377 36.44s42.301-21.837 22.874-49.183c-18.144-25.5-32.059-38.172 43.268-81.858 0 0-118.238 29.53-61.765 94.6" fill="#E76F00"></path><path d="M233.364 295.442s9.767 8.047-10.757 14.273c-39.026 11.823-162.432 15.393-196.714.471-12.323-5.36 10.787-12.8 18.056-14.362 7.581-1.644 11.914-1.337 11.914-1.337-13.705-9.655-88.583 18.957-38.034 27.15 137.853 22.356 251.292-8.865 215.535-26.195M88.9 190.48s-62.771 14.91-22.228 20.323c17.118 2.292 51.243 1.774 83.03-.89 25.978-2.19 52.063-6.85 52.063-6.85s-9.16 3.923-15.787 8.448c-63.744 16.765-186.886 8.966-151.435-8.183 29.981-14.492 54.358-12.848 54.358-12.848M201.506 253.422c64.8-33.672 34.839-66.03 13.927-61.67-5.126 1.066-7.411 1.99-7.411 1.99s1.903-3.34 5.537-4.79c41.37-14.545 73.187 42.897-13.355 65.647 0 0 .98-.88 1.302-1.177" fill="#5382A1"></path><path d="M162.439.371s35.887 35.9-34.037 91.101c-56.071 44.282-12.786 69.53-.023 98.377-32.73-29.53-56.75-55.526-40.635-79.72C111.395 74.612 176.918 57.394 162.439.37" fill="#E76F00"></path><path d="M95.268 344.665c62.199 3.982 157.712-2.209 159.974-31.64 0 0-4.348 11.158-51.404 20.018-53.088 9.99-118.564 8.824-157.399 2.421 0 0 7.95 6.58 48.83 9.201" fill="#5382A1"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Java</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-php" role="menuitem" data-index="6" href="https://www.w3schools.com/php/phptryit.asp?filename=tryphp_intro" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="24" fill="#777BB4" viewBox="0 5.4 24 13.2"><path d="M7.01 10.207h-.944l-.515 2.648h.838c.556 0 .97-.105 1.242-.314.272-.21.455-.559.55-1.049.092-.47.05-.802-.124-.995-.175-.193-.523-.29-1.047-.29zM12 5.688C5.373 5.688 0 8.514 0 12s5.373 6.313 12 6.313S24 15.486 24 12c0-3.486-5.373-6.312-12-6.312zm-3.26 7.451c-.261.25-.575.438-.917.551-.336.108-.765.164-1.285.164H5.357l-.327 1.681H3.652l1.23-6.326h2.65c.797 0 1.378.209 1.744.628.366.418.476 1.002.33 1.752a2.836 2.836 0 0 1-.305.847c-.143.255-.33.49-.561.703zm4.024.715l.543-2.799c.063-.318.039-.536-.068-.651-.107-.116-.336-.174-.687-.174H11.46l-.704 3.625H9.388l1.23-6.327h1.367l-.327 1.682h1.218c.767 0 1.295.134 1.586.401s.378.7.263 1.299l-.572 2.944h-1.389zm7.597-2.265a2.782 2.782 0 0 1-.305.847c-.143.255-.33.49-.561.703a2.44 2.44 0 0 1-.917.551c-.336.108-.765.164-1.286.164h-1.18l-.327 1.682h-1.378l1.23-6.326h2.649c.797 0 1.378.209 1.744.628.366.417.477 1.001.331 1.751zM17.766 10.207h-.943l-.516 2.648h.838c.557 0 .971-.105 1.242-.314.272-.21.455-.559.551-1.049.092-.47.049-.802-.125-.995s-.524-.29-1.047-.29z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">PHP</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-c" role="menuitem" data-index="7" href="https://www.w3schools.com/c/tryc.php?filename=demo_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#A8B9CC" viewBox="0 0 24 24"><path d="M16.5921 9.1962s-.354-3.298-3.627-3.39c-3.2741-.09-4.9552 2.474-4.9552 6.14 0 3.6651 1.858 6.5972 5.0451 6.5972 3.184 0 3.5381-3.665 3.5381-3.665l6.1041.365s.36 3.31-2.196 5.836c-2.552 2.5241-5.6901 2.9371-7.8762 2.9201-2.19-.017-5.2261.034-8.1602-2.97-2.938-3.0101-3.436-5.9302-3.436-8.8002 0-2.8701.556-6.6702 4.047-9.5502C7.444.72 9.849 0 12.254 0c10.0422 0 10.7172 9.2602 10.7172 9.2602z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">C</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-cpp" role="menuitem" data-index="8" href="https://www.w3schools.com/cpp/trycpp.asp?filename=demo_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#00599C" viewBox="0 0 24 24"><path d="M22.394 6c-.167-.29-.398-.543-.652-.69L12.926.22c-.509-.294-1.34-.294-1.848 0L2.26 5.31c-.508.293-.923 1.013-.923 1.6v10.18c0 .294.104.62.271.91.167.29.398.543.652.69l8.816 5.09c.508.293 1.34.293 1.848 0l8.816-5.09c.254-.147.485-.4.652-.69.167-.29.27-.616.27-.91V6.91c.003-.294-.1-.62-.268-.91zM12 19.11c-3.92 0-7.109-3.19-7.109-7.11 0-3.92 3.19-7.11 7.11-7.11a7.133 7.133 0 016.156 3.553l-3.076 1.78a3.567 3.567 0 00-3.08-1.78A3.56 3.56 0 008.444 12 3.56 3.56 0 0012 15.555a3.57 3.57 0 003.08-1.778l3.078 1.78A7.135 7.135 0 0112 19.11zm7.11-6.715h-.79v.79h-.79v-.79h-.79v-.79h.79v-.79h.79v.79h.79zm2.962 0h-.79v.79h-.79v-.79h-.79v-.79h.79v-.79h.79v.79h.79z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">C++</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-cs" role="menuitem" data-index="9" href="https://www.w3schools.com/cs/trycs.php?filename=demo_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#239120" viewBox="0 0 24 24"><path d="M1.194 7.543v8.913c0 1.103.588 2.122 1.544 2.674l7.718 4.456a3.086 3.086 0 0 0 3.088 0l7.718-4.456a3.087 3.087 0 0 0 1.544-2.674V7.543a3.084 3.084 0 0 0-1.544-2.673L13.544.414a3.086 3.086 0 0 0-3.088 0L2.738 4.87a3.085 3.085 0 0 0-1.544 2.673Zm5.403 2.914v3.087a.77.77 0 0 0 .772.772.773.773 0 0 0 .772-.772.773.773 0 0 1 1.317-.546.775.775 0 0 1 .226.546 2.314 2.314 0 1 1-4.631 0v-3.087c0-.615.244-1.203.679-1.637a2.312 2.312 0 0 1 3.274 0c.434.434.678 1.023.678 1.637a.769.769 0 0 1-.226.545.767.767 0 0 1-1.091 0 .77.77 0 0 1-.226-.545.77.77 0 0 0-.772-.772.771.771 0 0 0-.772.772Zm12.35 3.087a.77.77 0 0 1-.772.772h-.772v.772a.773.773 0 0 1-1.544 0v-.772h-1.544v.772a.773.773 0 0 1-1.317.546.775.775 0 0 1-.226-.546v-.772H12a.771.771 0 1 1 0-1.544h.772v-1.543H12a.77.77 0 1 1 0-1.544h.772v-.772a.773.773 0 0 1 1.317-.546.775.775 0 0 1 .226.546v.772h1.544v-.772a.773.773 0 0 1 1.544 0v.772h.772a.772.772 0 0 1 0 1.544h-.772v1.543h.772a.776.776 0 0 1 .772.772Zm-3.088-2.315h-1.544v1.543h1.544v-1.543Z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">C#</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-typescript" role="menuitem" data-index="10" href="https://www.w3schools.com/typescript/trytypescript.php?filename=demo_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#3178C6" viewBox="0 0 24 24"><path d="M1.125 0C.502 0 0 .502 0 1.125v21.75C0 23.498.502 24 1.125 24h21.75c.623 0 1.125-.502 1.125-1.125V1.125C24 .502 23.498 0 22.875 0zm17.363 9.75c.612 0 1.154.037 1.627.111a6.38 6.38 0 0 1 1.306.34v2.458a3.95 3.95 0 0 0-.643-.361 5.093 5.093 0 0 0-.717-.26 5.453 5.453 0 0 0-1.426-.2c-.3 0-.573.028-.819.086a2.1 2.1 0 0 0-.623.242c-.17.104-.3.229-.393.374a.888.888 0 0 0-.14.49c0 .196.053.373.156.529.104.156.252.304.443.444s.423.276.696.41c.273.135.582.274.926.416.47.197.892.407 1.266.628.374.222.695.473.963.753.268.279.472.598.614.957.142.359.214.776.214 1.253 0 .657-.125 1.21-.373 1.656a3.033 3.033 0 0 1-1.012 1.085 4.38 4.38 0 0 1-1.487.596c-.566.12-1.163.18-1.79.18a9.916 9.916 0 0 1-1.84-.164 5.544 5.544 0 0 1-1.512-.493v-2.63a5.033 5.033 0 0 0 3.237 1.2c.333 0 .624-.03.872-.09.249-.06.456-.144.623-.25.166-.108.29-.234.373-.38a1.023 1.023 0 0 0-.074-1.089 2.12 2.12 0 0 0-.537-.5 5.597 5.597 0 0 0-.807-.444 27.72 27.72 0 0 0-1.007-.436c-.918-.383-1.602-.852-2.053-1.405-.45-.553-.676-1.222-.676-2.005 0-.614.123-1.141.369-1.582.246-.441.58-.804 1.004-1.089a4.494 4.494 0 0 1 1.47-.629 7.536 7.536 0 0 1 1.77-.201zm-10.14.71h4.853v1.535H11.9V20.1H9.868v-8.108H7.478V10.46h.87z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">TypeScript</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-react" role="menuitem" data-index="11" href="https://www.w3schools.com/react/tryit.asp?filename=tryreact_es6_class" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#61DAFB" viewBox="0 0 24 24"><path d="M14.23 12.004a2.236 2.236 0 0 1-2.235 2.236 2.236 2.236 0 0 1-2.236-2.236 2.236 2.236 0 0 1 2.235-2.236 2.236 2.236 0 0 1 2.236 2.236zm2.648-10.69c-1.346 0-3.107.96-4.888 2.622-1.78-1.653-3.542-2.602-4.887-2.602-.41 0-.783.093-1.106.278-1.375.793-1.683 3.264-.973 6.365C1.98 8.917 0 10.42 0 12.004c0 1.59 1.99 3.097 5.043 4.03-.704 3.113-.39 5.588.988 6.38.32.187.69.275 1.102.275 1.345 0 3.107-.96 4.888-2.624 1.78 1.654 3.542 2.603 4.887 2.603.41 0 .783-.09 1.106-.275 1.374-.792 1.683-3.263.973-6.365C22.02 15.096 24 13.59 24 12.004c0-1.59-1.99-3.097-5.043-4.032.704-3.11.39-5.587-.988-6.38-.318-.184-.688-.277-1.092-.278zm-.005 1.09v.006c.225 0 .406.044.558.127.666.382.955 1.835.73 3.704-.054.46-.142.945-.25 1.44-.96-.236-2.006-.417-3.107-.534-.66-.905-1.345-1.727-2.035-2.447 1.592-1.48 3.087-2.292 4.105-2.295zm-9.77.02c1.012 0 2.514.808 4.11 2.28-.686.72-1.37 1.537-2.02 2.442-1.107.117-2.154.298-3.113.538-.112-.49-.195-.964-.254-1.42-.23-1.868.054-3.32.714-3.707.19-.09.4-.127.563-.132zm4.882 3.05c.455.468.91.992 1.36 1.564-.44-.02-.89-.034-1.345-.034-.46 0-.915.01-1.36.034.44-.572.895-1.096 1.345-1.565zM12 8.1c.74 0 1.477.034 2.202.093.406.582.802 1.203 1.183 1.86.372.64.71 1.29 1.018 1.946-.308.655-.646 1.31-1.013 1.95-.38.66-.773 1.288-1.18 1.87-.728.063-1.466.098-2.21.098-.74 0-1.477-.035-2.202-.093-.406-.582-.802-1.204-1.183-1.86-.372-.64-.71-1.29-1.018-1.946.303-.657.646-1.313 1.013-1.954.38-.66.773-1.286 1.18-1.868.728-.064 1.466-.098 2.21-.098zm-3.635.254c-.24.377-.48.763-.704 1.16-.225.39-.435.782-.635 1.174-.265-.656-.49-1.31-.676-1.947.64-.15 1.315-.283 2.015-.386zm7.26 0c.695.103 1.365.23 2.006.387-.18.632-.405 1.282-.66 1.933-.2-.39-.41-.783-.64-1.174-.225-.392-.465-.774-.705-1.146zm3.063.675c.484.15.944.317 1.375.498 1.732.74 2.852 1.708 2.852 2.476-.005.768-1.125 1.74-2.857 2.475-.42.18-.88.342-1.355.493-.28-.958-.646-1.956-1.1-2.98.45-1.017.81-2.01 1.085-2.962zm-13.395.004c.278.96.645 1.957 1.1 2.98-.45 1.017-.812 2.01-1.086 2.964-.484-.15-.944-.318-1.375-.498-1.732-.74-2.852-1.708-2.852-2.476.005-.768 1.125-1.74 2.857-2.474.42-.18.88-.342 1.356-.494zm11.678 4.28c.265.657.49 1.312.676 1.948-.64.15-1.315.283-2.015.386-.24-.375-.48-.762-.705-1.158-.225-.39-.435-.783-.636-1.174.265.655.49 1.31.68 1.998zm-9.945.02c.19-.689.41-1.342.679-1.998-.2.392-.41.783-.64 1.174-.225.396-.465.783-.704 1.158-.695-.103-1.365-.23-2.006-.386.18-.636.405-1.29.66-1.943zM17.92 16.32c.112.493.2.968.254 1.423.23 1.868-.054 3.32-.714 3.708-.147.09-.338.128-.563.128-1.012 0-2.514-.807-4.11-2.28.686-.72 1.37-1.536 2.02-2.44 1.107-.118 2.154-.3 3.113-.54zm-11.83.01c.96.234 2.006.415 3.107.532.66.905 1.345 1.727 2.035 2.446-1.595 1.483-3.092 2.295-4.11 2.295-.22-.005-.406-.05-.553-.132-.666-.38-.955-1.834-.73-3.703.054-.46.142-.944.25-1.438zm4.56.64c.44.02.89.034 1.345.034.46 0 .915-.01 1.36-.034-.44.572-.895 1.095-1.345 1.565-.455-.47-.91-.993-1.36-1.565z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">React</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-jquery" role="menuitem" data-index="12" href="https://www.w3schools.com/jquery/tryit.asp?filename=tryjquery_hide" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#0769AD" viewBox="0 0 24 24"><path d="M1.525 5.87c-2.126 3.054-1.862 7.026-.237 10.269.037.079.078.154.118.229.023.052.049.1.077.15.013.027.031.056.047.082.026.052.054.102.081.152l.157.266c.03.049.057.097.09.146.056.094.12.187.178.281.026.04.05.078.079.117a6.368 6.368 0 00.31.445c.078.107.156.211.24.315.027.038.058.076.086.115l.22.269c.028.03.055.067.084.099.098.118.202.233.306.35l.005.006a3.134 3.134 0 00.425.44c.08.083.16.165.245.245l.101.097c.111.105.223.209.34.309.002 0 .003.002.005.003l.057.05c.102.089.205.178.31.26l.125.105c.085.068.174.133.26.2l.137.105c.093.07.192.139.287.207.035.025.07.05.106.073l.03.023.28.185.12.08c.148.094.294.184.44.272.041.02.084.044.123.068.108.062.22.125.329.183.06.034.122.063.184.094.075.042.153.083.234.125a.324.324 0 01.056.023c.033.015.064.031.096.047.12.06.245.118.375.175.024.01.05.02.076.034.144.063.289.123.438.182.034.01.07.027.105.04.135.051.274.103.411.152l.05.018c.154.052.305.102.46.15.036.01.073.023.111.033.16.048.314.105.474.137 10.273 1.872 13.258-6.177 13.258-6.177-2.508 3.266-6.958 4.127-11.174 3.169-.156-.036-.312-.086-.47-.132a13.539 13.539 0 01-.567-.182l-.062-.024c-.136-.046-.267-.097-.4-.148a1.615 1.615 0 00-.11-.04c-.148-.06-.29-.121-.433-.184-.031-.01-.057-.024-.088-.036a23.44 23.44 0 01-.362-.17 1.485 1.485 0 01-.106-.052c-.094-.044-.188-.095-.28-.143a3.947 3.947 0 01-.187-.096c-.114-.06-.227-.125-.34-.187-.034-.024-.073-.044-.112-.066a15.922 15.922 0 01-.439-.27 2.107 2.107 0 01-.118-.078 6.01 6.01 0 01-.312-.207c-.035-.023-.067-.048-.103-.073a9.553 9.553 0 01-.295-.212c-.042-.034-.087-.066-.132-.1-.088-.07-.177-.135-.265-.208l-.118-.095a10.593 10.593 0 01-.335-.28.258.258 0 00-.037-.031l-.347-.316-.1-.094c-.082-.084-.166-.164-.25-.246l-.098-.1a9.081 9.081 0 01-.309-.323l-.015-.016c-.106-.116-.21-.235-.313-.355-.027-.03-.053-.064-.08-.097l-.227-.277a21.275 21.275 0 01-.34-.449C2.152 11.79 1.306 7.384 3.177 3.771m4.943-.473c-1.54 2.211-1.454 5.169-.254 7.508a9.111 9.111 0 00.678 1.133c.23.33.484.721.793.988.107.122.223.24.344.36l.09.09c.114.11.232.217.35.325l.016.013a9.867 9.867 0 00.414.342c.034.023.063.05.096.073.14.108.282.212.428.316l.015.009c.062.045.128.086.198.13.028.018.06.042.09.06.106.068.21.132.318.197.017.007.032.016.048.023.09.055.188.108.282.157.033.02.065.035.1.054.066.033.132.068.197.102l.032.014c.135.067.273.129.408.19.034.014.063.025.092.039.111.048.224.094.336.137.05.017.097.037.144.052.102.038.21.073.31.108l.14.045c.147.045.295.104.449.13C22.164 17.206 24 11.098 24 11.098c-1.653 2.38-4.852 3.513-8.261 2.628a8.04 8.04 0 01-.449-.13c-.048-.014-.09-.029-.136-.043-.104-.036-.211-.07-.312-.109l-.144-.054c-.113-.045-.227-.087-.336-.135-.034-.015-.065-.025-.091-.04-.14-.063-.281-.125-.418-.192l-.206-.107-.119-.06a5.673 5.673 0 01-.265-.15.62.62 0 01-.062-.035c-.106-.066-.217-.13-.318-.198-.034-.019-.065-.042-.097-.062l-.208-.136c-.144-.1-.285-.208-.428-.313-.032-.029-.063-.053-.094-.079-1.499-1.178-2.681-2.79-3.242-4.613-.59-1.897-.46-4.023.56-5.75m4.292-.147c-.909 1.334-.996 2.99-.37 4.46.665 1.563 2.024 2.79 3.608 3.37.065.025.128.046.196.07l.088.027c.092.03.185.063.28.084 4.381.845 5.567-2.25 5.886-2.704-1.043 1.498-2.792 1.857-4.938 1.335a4.85 4.85 0 01-.516-.16 6.352 6.352 0 01-.618-.254 6.53 6.53 0 01-1.082-.66c-1.922-1.457-3.113-4.236-1.859-6.5"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">jQuery</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-nodejs" role="menuitem" data-index="13" href="https://www.w3schools.com/nodejs/trynodejs.asp?filename=demo_intro_cmd" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#339933" viewBox="0 0 24 24"><path d="M11.998,24c-0.321,0-0.641-0.084-0.922-0.247l-2.936-1.737c-0.438-0.245-0.224-0.332-0.08-0.383 c0.585-0.203,0.703-0.25,1.328-0.604c0.065-0.037,0.151-0.023,0.218,0.017l2.256,1.339c0.082,0.045,0.197,0.045,0.272,0l8.795-5.076 c0.082-0.047,0.134-0.141,0.134-0.238V6.921c0-0.099-0.053-0.192-0.137-0.242l-8.791-5.072c-0.081-0.047-0.189-0.047-0.271,0 L3.075,6.68C2.99,6.729,2.936,6.825,2.936,6.921v10.15c0,0.097,0.054,0.189,0.139,0.235l2.409,1.392 c1.307,0.654,2.108-0.116,2.108-0.89V7.787c0-0.142,0.114-0.253,0.256-0.253h1.115c0.139,0,0.255,0.112,0.255,0.253v10.021 c0,1.745-0.95,2.745-2.604,2.745c-0.508,0-0.909,0-2.026-0.551L2.28,18.675c-0.57-0.329-0.922-0.945-0.922-1.604V6.921 c0-0.659,0.353-1.275,0.922-1.603l8.795-5.082c0.557-0.315,1.296-0.315,1.848,0l8.794,5.082c0.57,0.329,0.924,0.944,0.924,1.603 v10.15c0,0.659-0.354,1.273-0.924,1.604l-8.794,5.078C12.643,23.916,12.324,24,11.998,24z M19.099,13.993 c0-1.9-1.284-2.406-3.987-2.763c-2.731-0.361-3.009-0.548-3.009-1.187c0-0.528,0.235-1.233,2.258-1.233 c1.807,0,2.473,0.389,2.747,1.607c0.024,0.115,0.129,0.199,0.247,0.199h1.141c0.071,0,0.138-0.031,0.186-0.081 c0.048-0.054,0.074-0.123,0.067-0.196c-0.177-2.098-1.571-3.076-4.388-3.076c-2.508,0-4.004,1.058-4.004,2.833 c0,1.925,1.488,2.457,3.895,2.695c2.88,0.282,3.103,0.703,3.103,1.269c0,0.983-0.789,1.402-2.642,1.402 c-2.327,0-2.839-0.584-3.011-1.742c-0.02-0.124-0.126-0.215-0.253-0.215h-1.137c-0.141,0-0.254,0.112-0.254,0.253 c0,1.482,0.806,3.248,4.655,3.248C17.501,17.007,19.099,15.91,19.099,13.993z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Node.js</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-vue" role="menuitem" data-index="14" href="https://www.w3schools.com/vue/tryit.php?filename=tryvue_helloWorld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#4FC08D" viewBox="0 0 24 24"><path d="M24,1.61H14.06L12,5.16,9.94,1.61H0L12,22.39ZM12,14.08,5.16,2.23H9.59L12,6.41l2.41-4.18h4.43Z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Vue</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-mysql" role="menuitem" data-index="15" href="https://www.w3schools.com/mysql/trymysql.asp?filename=trysql_select_all" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" viewBox="0 0 128 128"><path fill="#4479A1" d="M116.948 97.807c-6.863-.187-12.104.452-16.585 2.341-1.273.537-3.305.552-3.513 2.147.7.733.809 1.829 1.365 2.731 1.069 1.73 2.876 4.052 4.488 5.268 1.762 1.33 3.572 2.751 5.465 3.902 3.357 2.047 7.107 3.217 10.336 5.268 1.906 1.21 3.799 2.733 5.658 4.097.922.675 1.538 1.724 2.732 2.147v-.194c-.628-.8-.79-1.898-1.365-2.732l-2.537-2.537c-2.48-3.292-5.629-6.184-8.976-8.585-2.669-1.916-8.642-4.504-9.75-7.708l-.195-.195c1.906-.214 4.128-.898 5.854-1.367 2.93-.786 5.533-.583 8.561-1.365l4.097-1.171v-.78c-1.531-1.571-2.623-3.651-4.292-5.073-4.37-3.72-9.138-7.437-14.048-10.527-2.724-1.718-6.089-2.835-8.976-4.292-.971-.491-2.677-.746-3.318-1.559-1.517-1.932-2.342-4.382-3.513-6.633-2.449-4.717-4.859-9.868-7.023-14.829-1.479-3.384-2.44-6.721-4.293-9.75-8.86-14.569-18.396-23.358-33.169-32.002-3.144-1.838-6.929-2.563-10.919-3.513-2.145-.129-4.292-.26-6.44-.391-1.311-.546-2.673-2.149-3.902-2.927-4.894-3.092-17.448-9.817-21.072-.975-2.289 5.581 3.421 11.025 5.462 13.854 1.434 1.982 3.269 4.207 4.293 6.437.675 1.467.79 2.938 1.367 4.489 1.421 3.822 2.656 7.98 4.487 11.502.927 1.788 1.949 3.67 3.122 5.268.718.981 1.951 1.413 2.145 2.927-1.204 1.686-1.273 4.304-1.95 6.44-3.05 9.615-1.895 21.567 2.537 28.652 1.36 2.186 4.567 6.871 8.975 5.073 3.856-1.57 2.995-6.438 4.098-10.725.249-.972.096-1.689.585-2.341v.194l3.513 7.023c2.6 4.187 7.212 8.562 11.112 11.502 2.027 1.531 3.623 4.177 6.244 5.073v-.391h-.195c-.508-.791-1.288-1.115-1.952-1.755-1.525-1.48-3.221-3.312-4.487-4.975-3.559-4.82-6.703-10.1-9.556-15.609-1.369-2.672-2.561-5.622-3.707-8.39-.445-1.084-.44-2.727-1.364-3.318-1.263 1.958-3.126 3.542-4.098 5.854-1.561 3.696-1.762 8.204-2.341 12.878-.342.122-.19.038-.391.194-2.718-.655-3.672-3.452-4.683-5.853-2.554-6.07-3.029-15.842-.781-22.829.582-1.809 3.21-7.501 2.146-9.165-.508-1.666-2.184-2.63-3.121-3.903-1.161-1.574-2.319-3.646-3.124-5.464-2.09-4.731-3.066-10.035-5.267-14.828-1.053-2.284-2.832-4.585-4.293-6.634-1.617-2.252-3.429-3.912-4.683-6.635-.445-.968-1.051-2.518-.39-3.513.21-.671.507-.951 1.171-1.17 1.133-.873 4.286.29 5.462.779 3.129 1.3 5.741 2.538 8.39 4.294 1.271.844 2.559 2.475 4.097 2.927h1.756c2.747.631 5.824.195 8.39.975 4.532 1.399 8.592 3.582 12.292 5.855 11.246 7.102 20.441 17.21 26.697 29.433 1.011 1.942 1.45 3.794 2.341 5.854 1.798 4.153 4.063 8.426 5.853 12.488 1.786 4.048 3.526 8.13 6.05 11.502 1.327 1.772 6.451 2.723 8.78 3.708 1.632.689 4.307 1.409 5.854 2.34 3.071 1.836 6.051 4.034 8.975 6.05 1.461 1.01 5.969 3.21 6.244 5.073z"></path><path fill="#4479A1" d="M29.434 23.944c-1.453-.027-2.479.157-3.513.389v.196h.195c.683 1.402 1.888 2.307 2.731 3.513.65 1.337 1.27 2.674 1.952 4.01l.195-.195c1.212-.856 1.768-2.221 1.756-4.293-.484-.505-.555-1.135-.975-1.757-.556-.811-1.625-1.27-2.341-1.863z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">MySQL</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-postgresql" role="menuitem" data-index="16" href="https://www.w3schools.com/postgresql/trypostgresql.php?filename=demo_order_by" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#4169E1" viewBox="0 0 24 24"><path d="M23.5594 14.7228a.5269.5269 0 0 0-.0563-.1191c-.139-.2632-.4768-.3418-1.0074-.2321-1.6533.3411-2.2935.1312-2.5256-.0191 1.342-2.0482 2.445-4.522 3.0411-6.8297.2714-1.0507.7982-3.5237.1222-4.7316a1.5641 1.5641 0 0 0-.1509-.235C21.6931.9086 19.8007.0248 17.5099.0005c-1.4947-.0158-2.7705.3461-3.1161.4794a9.449 9.449 0 0 0-.5159-.0816 8.044 8.044 0 0 0-1.3114-.1278c-1.1822-.0184-2.2038.2642-3.0498.8406-.8573-.3211-4.7888-1.645-7.2219.0788C.9359 2.1526.3086 3.8733.4302 6.3043c.0409.818.5069 3.334 1.2423 5.7436.4598 1.5065.9387 2.7019 1.4334 3.582.553.9942 1.1259 1.5933 1.7143 1.7895.4474.1491 1.1327.1441 1.8581-.7279.8012-.9635 1.5903-1.8258 1.9446-2.2069.4351.2355.9064.3625 1.39.3772a.0569.0569 0 0 0 .0004.0041 11.0312 11.0312 0 0 0-.2472.3054c-.3389.4302-.4094.5197-1.5002.7443-.3102.064-1.1344.2339-1.1464.8115-.0025.1224.0329.2309.0919.3268.2269.4231.9216.6097 1.015.6331 1.3345.3335 2.5044.092 3.3714-.6787-.017 2.231.0775 4.4174.3454 5.0874.2212.5529.7618 1.9045 2.4692 1.9043.2505 0 .5263-.0291.8296-.0941 1.7819-.3821 2.5557-1.1696 2.855-2.9059.1503-.8707.4016-2.8753.5388-4.1012.0169-.0703.0357-.1207.057-.1362.0007-.0005.0697-.0471.4272.0307a.3673.3673 0 0 0 .0443.0068l.2539.0223.0149.001c.8468.0384 1.9114-.1426 2.5312-.4308.6438-.2988 1.8057-1.0323 1.5951-1.6698zM2.371 11.8765c-.7435-2.4358-1.1779-4.8851-1.2123-5.5719-.1086-2.1714.4171-3.6829 1.5623-4.4927 1.8367-1.2986 4.8398-.5408 6.108-.13-.0032.0032-.0066.0061-.0098.0094-2.0238 2.044-1.9758 5.536-1.9708 5.7495-.0002.0823.0066.1989.0162.3593.0348.5873.0996 1.6804-.0735 2.9184-.1609 1.1504.1937 2.2764.9728 3.0892.0806.0841.1648.1631.2518.2374-.3468.3714-1.1004 1.1926-1.9025 2.1576-.5677.6825-.9597.5517-1.0886.5087-.3919-.1307-.813-.5871-1.2381-1.3223-.4796-.839-.9635-2.0317-1.4155-3.5126zm6.0072 5.0871c-.1711-.0428-.3271-.1132-.4322-.1772.0889-.0394.2374-.0902.4833-.1409 1.2833-.2641 1.4815-.4506 1.9143-1.0002.0992-.126.2116-.2687.3673-.4426a.3549.3549 0 0 0 .0737-.1298c.1708-.1513.2724-.1099.4369-.0417.156.0646.3078.26.3695.4752.0291.1016.0619.2945-.0452.4444-.9043 1.2658-2.2216 1.2494-3.1676 1.0128zm2.094-3.988-.0525.141c-.133.3566-.2567.6881-.3334 1.003-.6674-.0021-1.3168-.2872-1.8105-.8024-.6279-.6551-.9131-1.5664-.7825-2.5004.1828-1.3079.1153-2.4468.079-3.0586-.005-.0857-.0095-.1607-.0122-.2199.2957-.2621 1.6659-.9962 2.6429-.7724.4459.1022.7176.4057.8305.928.5846 2.7038.0774 3.8307-.3302 4.7363-.084.1866-.1633.3629-.2311.5454zm7.3637 4.5725c-.0169.1768-.0358.376-.0618.5959l-.146.4383a.3547.3547 0 0 0-.0182.1077c-.0059.4747-.054.6489-.115.8693-.0634.2292-.1353.4891-.1794 1.0575-.11 1.4143-.8782 2.2267-2.4172 2.5565-1.5155.3251-1.7843-.4968-2.0212-1.2217a6.5824 6.5824 0 0 0-.0769-.2266c-.2154-.5858-.1911-1.4119-.1574-2.5551.0165-.5612-.0249-1.9013-.3302-2.6462.0044-.2932.0106-.5909.019-.8918a.3529.3529 0 0 0-.0153-.1126 1.4927 1.4927 0 0 0-.0439-.208c-.1226-.4283-.4213-.7866-.7797-.9351-.1424-.059-.4038-.1672-.7178-.0869.067-.276.1831-.5875.309-.9249l.0529-.142c.0595-.16.134-.3257.213-.5012.4265-.9476 1.0106-2.2453.3766-5.1772-.2374-1.0981-1.0304-1.6343-2.2324-1.5098-.7207.0746-1.3799.3654-1.7088.5321a5.6716 5.6716 0 0 0-.1958.1041c.0918-1.1064.4386-3.1741 1.7357-4.4823a4.0306 4.0306 0 0 1 .3033-.276.3532.3532 0 0 0 .1447-.0644c.7524-.5706 1.6945-.8506 2.802-.8325.4091.0067.8017.0339 1.1742.081 1.939.3544 3.2439 1.4468 4.0359 2.3827.8143.9623 1.2552 1.9315 1.4312 2.4543-1.3232-.1346-2.2234.1268-2.6797.779-.9926 1.4189.543 4.1729 1.2811 5.4964.1353.2426.2522.4522.2889.5413.2403.5825.5515.9713.7787 1.2552.0696.087.1372.1714.1885.245-.4008.1155-1.1208.3825-1.0552 1.717-.0123.1563-.0423.4469-.0834.8148-.0461.2077-.0702.4603-.0994.7662zm.8905-1.6211c-.0405-.8316.2691-.9185.5967-1.0105a2.8566 2.8566 0 0 0 .135-.0406 1.202 1.202 0 0 0 .1342.103c.5703.3765 1.5823.4213 3.0068.1344-.2016.1769-.5189.3994-.9533.6011-.4098.1903-1.0957.333-1.7473.3636-.7197.0336-1.0859-.0807-1.1721-.151zm.5695-9.2712c-.0059.3508-.0542.6692-.1054 1.0017-.055.3576-.112.7274-.1264 1.1762-.0142.4368.0404.8909.0932 1.3301.1066.887.216 1.8003-.2075 2.7014a3.5272 3.5272 0 0 1-.1876-.3856c-.0527-.1276-.1669-.3326-.3251-.6162-.6156-1.1041-2.0574-3.6896-1.3193-4.7446.3795-.5427 1.3408-.5661 2.1781-.463zm.2284 7.0137a12.3762 12.3762 0 0 0-.0853-.1074l-.0355-.0444c.7262-1.1995.5842-2.3862.4578-3.4385-.0519-.4318-.1009-.8396-.0885-1.2226.0129-.4061.0666-.7543.1185-1.0911.0639-.415.1288-.8443.1109-1.3505.0134-.0531.0188-.1158.0118-.1902-.0457-.4855-.5999-1.938-1.7294-3.253-.6076-.7073-1.4896-1.4972-2.6889-2.0395.5251-.1066 1.2328-.2035 2.0244-.1859 2.0515.0456 3.6746.8135 4.8242 2.2824a.908.908 0 0 1 .0667.1002c.7231 1.3556-.2762 6.2751-2.9867 10.5405zm-8.8166-6.1162c-.025.1794-.3089.4225-.6211.4225a.5821.5821 0 0 1-.0809-.0056c-.1873-.026-.3765-.144-.5059-.3156-.0458-.0605-.1203-.178-.1055-.2844.0055-.0401.0261-.0985.0925-.1488.1182-.0894.3518-.1226.6096-.0867.3163.0441.6426.1938.6113.4186zm7.9305-.4114c.0111.0792-.049.201-.1531.3102-.0683.0717-.212.1961-.4079.2232a.5456.5456 0 0 1-.075.0052c-.2935 0-.5414-.2344-.5607-.3717-.024-.1765.2641-.3106.5611-.352.297-.0414.6111.0088.6356.1851z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">PostgreSQL</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-git" role="menuitem" data-index="17" href="https://www.w3schools.com/git/trygit.php?filename=demo_git_install_version" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#F05032" viewBox="0 0 24 24"><path d="M23.546 10.93L13.067.452c-.604-.603-1.582-.603-2.188 0L8.708 2.627l2.76 2.76c.645-.215 1.379-.07 1.889.441.516.515.658 1.258.438 1.9l2.66 2.66c.645-.222 1.387-.078 1.9.435.721.72.721 1.884 0 2.604-.72.719-1.886.719-2.605 0-.538-.536-.67-1.32-.4-1.978l-2.48-2.48v6.53c.175.086.34.197.478.336.72.72.72 1.884 0 2.604-.72.719-1.884.719-2.604 0-.72-.72-.72-1.885 0-2.604.18-.18.39-.318.619-.412V9.305c-.228-.094-.44-.233-.619-.412-.544-.542-.676-1.338-.396-2.001L7.636 4.17 1.452 10.354c-.604.604-.604 1.582 0 2.186l10.48 10.477c.604.604 1.582.604 2.186 0l10.43-10.43c.604-.603.604-1.582-.002-2.187"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Git</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-bash" role="menuitem" data-index="18" href="https://www.w3schools.com/bash/trybash.php?filename=demo_bash_index" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="38" height="38" fill="#2b3137" viewBox="0 0 24 24"><path d="M21.038,4.9l-7.577-4.498C13.009,0.134,12.505,0,12,0c-0.505,0-1.009,0.134-1.462,0.403L2.961,4.9 C2.057,5.437,1.5,6.429,1.5,7.503v8.995c0,1.073,0.557,2.066,1.462,2.603l7.577,4.497C10.991,23.866,11.495,24,12,24 c0.505,0,1.009-0.134,1.461-0.402l7.577-4.497c0.904-0.537,1.462-1.529,1.462-2.603V7.503C22.5,6.429,21.943,5.437,21.038,4.9z M15.17,18.946l0.013,0.646c0.001,0.078-0.05,0.167-0.111,0.198l-0.383,0.22c-0.061,0.031-0.111-0.007-0.112-0.085L14.57,19.29 c-0.328,0.136-0.66,0.169-0.872,0.084c-0.04-0.016-0.057-0.075-0.041-0.142l0.139-0.584c0.011-0.046,0.036-0.092,0.069-0.121 c0.012-0.011,0.024-0.02,0.036-0.026c0.022-0.011,0.043-0.014,0.062-0.006c0.229,0.077,0.521,0.041,0.802-0.101 c0.357-0.181,0.596-0.545,0.592-0.907c-0.003-0.328-0.181-0.465-0.613-0.468c-0.55,0.001-1.064-0.107-1.072-0.917 c-0.007-0.667,0.34-1.361,0.889-1.8l-0.007-0.652c-0.001-0.08,0.048-0.168,0.111-0.2l0.37-0.236 c0.061-0.031,0.111,0.007,0.112,0.087l0.006,0.653c0.273-0.109,0.511-0.138,0.726-0.088c0.047,0.012,0.067,0.076,0.048,0.151 l-0.144,0.578c-0.011,0.044-0.036,0.088-0.065,0.116c-0.012,0.012-0.025,0.021-0.038,0.028c-0.019,0.01-0.038,0.013-0.057,0.009 c-0.098-0.022-0.332-0.073-0.699,0.113c-0.385,0.195-0.52,0.53-0.517,0.778c0.003,0.297,0.155,0.387,0.681,0.396 c0.7,0.012,1.003,0.318,1.01,1.023C16.105,17.747,15.736,18.491,15.17,18.946z M19.143,17.859c0,0.06-0.008,0.116-0.058,0.145 l-1.916,1.164c-0.05,0.029-0.09,0.004-0.09-0.056v-0.494c0-0.06,0.037-0.093,0.087-0.122l1.887-1.129 c0.05-0.029,0.09-0.004,0.09,0.056V17.859z M20.459,6.797l-7.168,4.427c-0.894,0.523-1.553,1.109-1.553,2.187v8.833 c0,0.645,0.26,1.063,0.66,1.184c-0.131,0.023-0.264,0.039-0.398,0.039c-0.42,0-0.833-0.114-1.197-0.33L3.226,18.64 c-0.741-0.44-1.201-1.261-1.201-2.142V7.503c0-0.881,0.46-1.702,1.201-2.142l7.577-4.498c0.363-0.216,0.777-0.33,1.197-0.33 c0.419,0,0.833,0.114,1.197,0.33l7.577,4.498c0.624,0.371,1.046,1.013,1.164,1.732C21.686,6.557,21.12,6.411,20.459,6.797z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Bash</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-r" role="menuitem" data-index="19" href="https://www.w3schools.com/r/tryr.asp?filename=demo_default" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#276DC3" viewBox="0 0 24 24"><path d="M12 2.746c-6.627 0-12 3.599-12 8.037 0 3.897 4.144 7.144 9.64 7.88V16.26c-2.924-.915-4.925-2.755-4.925-4.877 0-3.035 4.084-5.494 9.12-5.494 5.038 0 8.757 1.683 8.757 5.494 0 1.976-.999 3.379-2.662 4.272.09.066.174.128.258.216.169.149.25.363.372.544 2.128-1.45 3.44-3.437 3.44-5.631 0-4.44-5.373-8.038-12-8.038zm-2.111 4.99v13.516l4.093-.002-.002-5.291h1.1c.225 0 .321.066.549.25.272.22.715.982.715.982l2.164 4.063 4.627-.002-2.864-4.826s-.086-.193-.265-.383a2.22 2.22 0 00-.582-.416c-.422-.214-1.149-.434-1.149-.434s3.578-.264 3.578-3.826c0-3.562-3.744-3.63-3.744-3.63zm4.127 2.93l2.478.002s1.149-.062 1.149 1.127c0 1.165-1.149 1.17-1.149 1.17h-2.478zm1.754 6.119c-.494.049-1.012.079-1.54.088v1.807a16.622 16.622 0 002.37-.473l-.471-.891s-.108-.183-.248-.394c-.039-.054-.08-.098-.111-.137z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">R</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-kotlin" role="menuitem" data-index="20" href="https://www.w3schools.com/kotlin/trykotlin.php?filename=demo_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#7F52FF" viewBox="0 0 24 24"><path d="M24 24H0V0h24L12 12Z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Kotlin</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-swift" role="menuitem" data-index="21" href="https://www.w3schools.com/swift/tryswift.asp?filename=demo_getstarted_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#E84E36" viewBox="0 0 24 24"><path d="M7.508 0c-.287 0-.573 0-.86.002-.241.002-.483.003-.724.01-.132.003-.263.009-.395.015A9.154 9.154 0 0 0 4.348.15 5.492 5.492 0 0 0 2.85.645 5.04 5.04 0 0 0 .645 2.848c-.245.48-.4.972-.495 1.5-.093.52-.122 1.05-.136 1.576a35.2 35.2 0 0 0-.012.724C0 6.935 0 7.221 0 7.508v8.984c0 .287 0 .575.002.862.002.24.005.481.012.722.014.526.043 1.057.136 1.576.095.528.25 1.02.495 1.5a5.03 5.03 0 0 0 2.205 2.203c.48.244.97.4 1.498.495.52.093 1.05.124 1.576.138.241.007.483.009.724.01.287.002.573.002.86.002h8.984c.287 0 .573 0 .86-.002.241-.001.483-.003.724-.01a10.523 10.523 0 0 0 1.578-.138 5.322 5.322 0 0 0 1.498-.495 5.035 5.035 0 0 0 2.203-2.203c.245-.48.4-.972.495-1.5.093-.52.124-1.05.138-1.576.007-.241.009-.481.01-.722.002-.287.002-.575.002-.862V7.508c0-.287 0-.573-.002-.86a33.662 33.662 0 0 0-.01-.724 10.5 10.5 0 0 0-.138-1.576 5.328 5.328 0 0 0-.495-1.5A5.039 5.039 0 0 0 21.152.645 5.32 5.32 0 0 0 19.654.15a10.493 10.493 0 0 0-1.578-.138 34.98 34.98 0 0 0-.722-.01C17.067 0 16.779 0 16.492 0H7.508zm6.035 3.41c4.114 2.47 6.545 7.162 5.549 11.131-.024.093-.05.181-.076.272l.002.001c2.062 2.538 1.5 5.258 1.236 4.745-1.072-2.086-3.066-1.568-4.088-1.043a6.803 6.803 0 0 1-.281.158l-.02.012-.002.002c-2.115 1.123-4.957 1.205-7.812-.022a12.568 12.568 0 0 1-5.64-4.838c.649.48 1.35.902 2.097 1.252 3.019 1.414 6.051 1.311 8.197-.002C9.651 12.73 7.101 9.67 5.146 7.191a10.628 10.628 0 0 1-1.005-1.384c2.34 2.142 6.038 4.83 7.365 5.576C8.69 8.408 6.208 4.743 6.324 4.86c4.436 4.47 8.528 6.996 8.528 6.996.154.085.27.154.36.213.085-.215.16-.437.224-.668.708-2.588-.09-5.548-1.893-7.992z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Swift</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-rust" role="menuitem" data-index="22" href="https://www.w3schools.com/rust/tryrust.php?filename=demo_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#000" viewBox="0 0 24 24"><path d="M23.8346 11.7033l-1.0073-.6236a13.7268 13.7268 0 00-.0283-.2936l.8656-.8069a.3483.3483 0 00-.1154-.578l-1.1066-.414a8.4958 8.4958 0 00-.087-.2856l.6904-.9587a.3462.3462 0 00-.2257-.5446l-1.1663-.1894a9.3574 9.3574 0 00-.1407-.2622l.49-1.0761a.3437.3437 0 00-.0274-.3361.3486.3486 0 00-.3006-.154l-1.1845.0416a6.7444 6.7444 0 00-.1873-.2268l.2723-1.153a.3472.3472 0 00-.417-.4172l-1.1532.2724a14.0183 14.0183 0 00-.2278-.1873l.0415-1.1845a.3442.3442 0 00-.49-.328l-1.076.491c-.0872-.0476-.1742-.0952-.2623-.1407l-.1903-1.1673A.3483.3483 0 0016.256.955l-.9597.6905a8.4867 8.4867 0 00-.2855-.086l-.414-1.1066a.3483.3483 0 00-.5781-.1154l-.8069.8666a9.2936 9.2936 0 00-.2936-.0284L12.2946.1683a.3462.3462 0 00-.5892 0l-.6236 1.0073a13.7383 13.7383 0 00-.2936.0284L9.9803.3374a.3462.3462 0 00-.578.1154l-.4141 1.1065c-.0962.0274-.1903.0567-.2855.086L7.744.955a.3483.3483 0 00-.5447.2258L7.009 2.348a9.3574 9.3574 0 00-.2622.1407l-1.0762-.491a.3462.3462 0 00-.49.328l.0416 1.1845a7.9826 7.9826 0 00-.2278.1873L3.8413 3.425a.3472.3472 0 00-.4171.4171l.2713 1.1531c-.0628.075-.1255.1509-.1863.2268l-1.1845-.0415a.3462.3462 0 00-.328.49l.491 1.0761a9.167 9.167 0 00-.1407.2622l-1.1662.1894a.3483.3483 0 00-.2258.5446l.6904.9587a13.303 13.303 0 00-.087.2855l-1.1065.414a.3483.3483 0 00-.1155.5781l.8656.807a9.2936 9.2936 0 00-.0283.2935l-1.0073.6236a.3442.3442 0 000 .5892l1.0073.6236c.008.0982.0182.1964.0283.2936l-.8656.8079a.3462.3462 0 00.1155.578l1.1065.4141c.0273.0962.0567.1914.087.2855l-.6904.9587a.3452.3452 0 00.2268.5447l1.1662.1893c.0456.088.0922.1751.1408.2622l-.491 1.0762a.3462.3462 0 00.328.49l1.1834-.0415c.0618.0769.1235.1528.1873.2277l-.2713 1.1541a.3462.3462 0 00.4171.4161l1.153-.2713c.075.0638.151.1255.2279.1863l-.0415 1.1845a.3442.3442 0 00.49.327l1.0761-.49c.087.0486.1741.0951.2622.1407l.1903 1.1662a.3483.3483 0 00.5447.2268l.9587-.6904a9.299 9.299 0 00.2855.087l.414 1.1066a.3452.3452 0 00.5781.1154l.8079-.8656c.0972.0111.1954.0203.2936.0294l.6236 1.0073a.3472.3472 0 00.5892 0l.6236-1.0073c.0982-.0091.1964-.0183.2936-.0294l.8069.8656a.3483.3483 0 00.578-.1154l.4141-1.1066a8.4626 8.4626 0 00.2855-.087l.9587.6904a.3452.3452 0 00.5447-.2268l.1903-1.1662c.088-.0456.1751-.0931.2622-.1407l1.0762.49a.3472.3472 0 00.49-.327l-.0415-1.1845a6.7267 6.7267 0 00.2267-.1863l1.1531.2713a.3472.3472 0 00.4171-.416l-.2713-1.1542c.0628-.0749.1255-.1508.1863-.2278l1.1845.0415a.3442.3442 0 00.328-.49l-.49-1.076c.0475-.0872.0951-.1742.1407-.2623l1.1662-.1893a.3483.3483 0 00.2258-.5447l-.6904-.9587.087-.2855 1.1066-.414a.3462.3462 0 00.1154-.5781l-.8656-.8079c.0101-.0972.0202-.1954.0283-.2936l1.0073-.6236a.3442.3442 0 000-.5892zm-6.7413 8.3551a.7138.7138 0 01.2986-1.396.714.714 0 11-.2997 1.396zm-.3422-2.3142a.649.649 0 00-.7715.5l-.3573 1.6685c-1.1035.501-2.3285.7795-3.6193.7795a8.7368 8.7368 0 01-3.6951-.814l-.3574-1.6684a.648.648 0 00-.7714-.499l-1.473.3158a8.7216 8.7216 0 01-.7613-.898h7.1676c.081 0 .1356-.0141.1356-.088v-2.536c0-.074-.0536-.0881-.1356-.0881h-2.0966v-1.6077h2.2677c.2065 0 1.1065.0587 1.394 1.2088.0901.3533.2875 1.5044.4232 1.8729.1346.413.6833 1.2381 1.2685 1.2381h3.5716a.7492.7492 0 00.1296-.0131 8.7874 8.7874 0 01-.8119.9526zM6.8369 20.024a.714.714 0 11-.2997-1.396.714.714 0 01.2997 1.396zM4.1177 8.9972a.7137.7137 0 11-1.304.5791.7137.7137 0 011.304-.579zm-.8352 1.9813l1.5347-.6824a.65.65 0 00.33-.8585l-.3158-.7147h1.2432v5.6025H3.5669a8.7753 8.7753 0 01-.2834-3.348zm6.7343-.5437V8.7836h2.9601c.153 0 1.0792.1772 1.0792.8697 0 .575-.7107.7815-1.2948.7815zm10.7574 1.4862c0 .2187-.008.4363-.0243.651h-.9c-.09 0-.1265.0586-.1265.1477v.413c0 .973-.5487 1.1846-1.0296 1.2382-.4576.0517-.9648-.1913-1.0275-.4717-.2704-1.5186-.7198-1.8436-1.4305-2.4034.8817-.5599 1.799-1.386 1.799-2.4915 0-1.1936-.819-1.9458-1.3769-2.3153-.7825-.5163-1.6491-.6195-1.883-.6195H5.4682a8.7651 8.7651 0 014.907-2.7699l1.0974 1.151a.648.648 0 00.9182.0213l1.227-1.1743a8.7753 8.7753 0 016.0044 4.2762l-.8403 1.8982a.652.652 0 00.33.8585l1.6178.7188c.0283.2875.0425.577.0425.8717zm-9.3006-9.5993a.7128.7128 0 11.984 1.0316.7137.7137 0 01-.984-1.0316zm8.3389 6.71a.7107.7107 0 01.9395-.3625.7137.7137 0 11-.9405.3635z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Rust</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-go" role="menuitem" data-index="23" href="https://www.w3schools.com/go/trygo.php?filename=demo_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#00ADD8" viewBox="0 0 24 24"><path d="M1.811 10.231c-.047 0-.058-.023-.035-.059l.246-.315c.023-.035.081-.058.128-.058h4.172c.046 0 .058.035.035.07l-.199.303c-.023.036-.082.07-.117.07zM.047 11.306c-.047 0-.059-.023-.035-.058l.245-.316c.023-.035.082-.058.129-.058h5.328c.047 0 .07.035.058.07l-.093.28c-.012.047-.058.07-.105.07zm2.828 1.075c-.047 0-.059-.035-.035-.07l.163-.292c.023-.035.07-.07.117-.07h2.337c.047 0 .07.035.07.082l-.023.28c0 .047-.047.082-.082.082zm12.129-2.36c-.736.187-1.239.327-1.963.514-.176.046-.187.058-.34-.117-.174-.199-.303-.327-.548-.444-.737-.362-1.45-.257-2.115.175-.795.514-1.204 1.274-1.192 2.22.011.935.654 1.706 1.577 1.835.795.105 1.46-.175 1.987-.77.105-.13.198-.27.315-.434H10.47c-.245 0-.304-.152-.222-.35.152-.362.432-.97.596-1.274a.315.315 0 01.292-.187h4.253c-.023.316-.023.631-.07.947a4.983 4.983 0 01-.958 2.29c-.841 1.11-1.94 1.8-3.33 1.986-1.145.152-2.209-.07-3.143-.77-.865-.655-1.356-1.52-1.484-2.595-.152-1.274.222-2.419.993-3.424.83-1.086 1.928-1.776 3.272-2.02 1.098-.2 2.15-.07 3.096.571.62.41 1.063.97 1.356 1.648.07.105.023.164-.117.2m3.868 6.461c-1.064-.024-2.034-.328-2.852-1.029a3.665 3.665 0 01-1.262-2.255c-.21-1.32.152-2.489.947-3.529.853-1.122 1.881-1.706 3.272-1.95 1.192-.21 2.314-.095 3.33.595.923.63 1.496 1.484 1.648 2.605.198 1.578-.257 2.863-1.344 3.962-.771.783-1.718 1.273-2.805 1.495-.315.06-.63.07-.934.106zm2.78-4.72c-.011-.153-.011-.27-.034-.387-.21-1.157-1.274-1.81-2.384-1.554-1.087.245-1.788.935-2.045 2.033-.21.912.234 1.835 1.075 2.21.643.28 1.285.244 1.905-.07.923-.48 1.425-1.228 1.484-2.233z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1055;&#1077;&#1088;&#1077;&#1081;&#1090;&#1080;</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-dart" role="menuitem" data-index="24" href="https://www.w3schools.com/dart/trydart.php?filename=demo_helloworld" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="#0175C2" viewBox="0 0 24 24"><path d="M4.105 4.105S9.158 1.58 11.684.316a3.079 3.079 0 0 1 1.481-.315c.766.047 1.677.788 1.677.788L24 9.948v9.789h-4.263V24H9.789l-9-9C.303 14.5 0 13.795 0 13.105c0-.319.18-.818.316-1.105l3.789-7.895zm.679.679v11.787c.002.543.021 1.024.498 1.508L10.204 23h8.533v-4.263L4.784 4.784zm12.055-.678c-.899-.896-1.809-1.78-2.74-2.643-.302-.267-.567-.468-1.07-.462-.37.014-.87.195-.87.195L6.341 4.105l10.498.001z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Dart</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-ruby" role="menuitem" data-index="25" href="https://www.w3schools.com/tryit/trycompiler.asp?filename=demo_ruby" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="currentColor" viewBox="0 0 24 24"><path d="M9.4 16.6 4.8 12l4.6-4.6L8 6l-6 6 6 6 1.4-1.4zm5.2 0 4.6-4.6-4.6-4.6L16 6l6 6-6 6-1.4-1.4z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Ruby</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-perl" role="menuitem" data-index="26" href="https://www.w3schools.com/tryit/trycompiler.asp?filename=demo_perl" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="currentColor" viewBox="0 0 24 24"><path d="M9.4 16.6 4.8 12l4.6-4.6L8 6l-6 6 6 6 1.4-1.4zm5.2 0 4.6-4.6-4.6-4.6L16 6l6 6-6 6-1.4-1.4z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Perl</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-scala" role="menuitem" data-index="27" href="https://www.w3schools.com/tryit/trycompiler.asp?filename=demo_scala" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="currentColor" viewBox="0 0 24 24"><path d="M9.4 16.6 4.8 12l4.6-4.6L8 6l-6 6 6 6 1.4-1.4zm5.2 0 4.6-4.6-4.6-4.6L16 6l6 6-6 6-1.4-1.4z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Scala</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-vbnet" role="menuitem" data-index="28" href="https://www.w3schools.com/tryit/trycompiler.asp?filename=demo_vbnet" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="currentColor" viewBox="0 0 24 24"><path d="M9.4 16.6 4.8 12l4.6-4.6L8 6l-6 6 6 6 1.4-1.4zm5.2 0 4.6-4.6-4.6-4.6L16 6l6 6-6 6-1.4-1.4z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">VB.NET</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-clojure" role="menuitem" data-index="29" href="https://www.w3schools.com/tryit/trycompiler.asp?filename=demo_clojure" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="currentColor" viewBox="0 0 24 24"><path d="M9.4 16.6 4.8 12l4.6-4.6L8 6l-6 6 6 6 1.4-1.4zm5.2 0 4.6-4.6-4.6-4.6L16 6l6 6-6 6-1.4-1.4z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Clojure</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-julia" role="menuitem" data-index="30" href="https://www.w3schools.com/tryit/trycompiler.asp?filename=demo_julia" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="currentColor" viewBox="0 0 24 24"><path d="M9.4 16.6 4.8 12l4.6-4.6L8 6l-6 6 6 6 1.4-1.4zm5.2 0 4.6-4.6-4.6-4.6L16 6l6 6-6 6-1.4-1.4z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">&#1070;&#1083;&#1080;&#1103;</font></font></span></a><a class="ws-langmenu-item ga-tryit ga-tryit-lang-fortran" role="menuitem" data-index="31" href="https://www.w3schools.com/tryit/trycompiler.asp?filename=demo_fortran" target="_blank" rel="noopener"><span class="ws-langmenu-icon"><svg aria-hidden="true" focusable="false" xmlns="http://www.w3.org/2000/svg" width="40" height="40" fill="currentColor" viewBox="0 0 24 24"><path d="M9.4 16.6 4.8 12l4.6-4.6L8 6l-6 6 6 6 1.4-1.4zm5.2 0 4.6-4.6-4.6-4.6L16 6l6 6-6 6-1.4-1.4z"></path></svg></span><span><font dir="auto" style="vertical-align: inherit;"><font dir="auto" style="vertical-align: inherit;">Fortran</font></font></span></a></div>

<iframe name="__tcfapiLocator" style="display: none;" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/saved_resource(2).html"></iframe><script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/main.v1.0.24.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>
<script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/main.v1.0.55.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>
<script src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/main.v1.0.11.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script>
<link rel="stylesheet" type="text/css" href="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/main.v1.0.11.css">


<iframe name="__gppLocator" style="display: none;" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/saved_resource(3).html"></iframe><div id="goog-gt-tt" class="VIpgJd-yAWNEb-L7lbkb skiptranslate" style="display: none; border-radius: 12px; margin: 0 0 0 -23px; padding: 0; font-family: 'Google Sans', Arial, sans-serif;" data-id=""><div id="goog-gt-vt" class="VIpgJd-yAWNEb-hvhgNd"><div class="VIpgJd-yAWNEb-hvhgNd-Ud7fr"><img src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/logo_translate_2026_color_1x_web_24dp.png" srcset="https://www.gstatic.com/images/branding/productlogos/translate_2026/v1/web-24dp/logo_translate_2026_color_2x_web_24dp.png 2x" width="24" height="24" alt=""><div class=" VIpgJd-yAWNEb-hvhgNd-IuizWc-i3jM8c " dir="ltr">&#1048;&#1089;&#1093;&#1086;&#1076;&#1085;&#1099;&#1081; &#1090;&#1077;&#1082;&#1089;&#1090;</div></div><div class="VIpgJd-yAWNEb-hvhgNd-k77Iif"><div id="goog-gt-original-text" class="VIpgJd-yAWNEb-nVMfcd-fmcmS VIpgJd-yAWNEb-hvhgNd-axAV1"></div></div><div class="VIpgJd-yAWNEb-hvhgNd-N7Eqid ltr"><div class="VIpgJd-yAWNEb-hvhgNd-N7Eqid-B7I4Od ltr" dir="ltr"><div class="VIpgJd-yAWNEb-hvhgNd-UTujCb">&#1054;&#1094;&#1077;&#1085;&#1080;&#1090;&#1077; &#1101;&#1090;&#1086;&#1090; &#1087;&#1077;&#1088;&#1077;&#1074;&#1086;&#1076;</div><div class="VIpgJd-yAWNEb-hvhgNd-eO9mKe">&#1042;&#1072;&#1096; &#1086;&#1090;&#1079;&#1099;&#1074; &#1087;&#1086;&#1084;&#1086;&#1078;&#1077;&#1090; &#1085;&#1072;&#1084; &#1091;&#1083;&#1091;&#1095;&#1096;&#1080;&#1090;&#1100; Google &#1055;&#1077;&#1088;&#1077;&#1074;&#1086;&#1076;&#1095;&#1080;&#1082;</div></div><div class="VIpgJd-yAWNEb-hvhgNd-xgov5 ltr"><button id="goog-gt-thumbUpButton" type="button" class="VIpgJd-yAWNEb-hvhgNd-bgm6sf" title="&#1061;&#1086;&#1088;&#1086;&#1096;&#1080;&#1081; &#1087;&#1077;&#1088;&#1077;&#1074;&#1086;&#1076;" aria-label="&#1061;&#1086;&#1088;&#1086;&#1096;&#1080;&#1081; &#1087;&#1077;&#1088;&#1077;&#1074;&#1086;&#1076;" aria-pressed="false"><span id="goog-gt-thumbUpIcon"><svg width="24" height="24" viewBox="0 0 24 24" focusable="false" class="VIpgJd-yAWNEb-hvhgNd-THI6Vb NMm5M"><path d="M21 7h-6.31l.95-4.57.03-.32c0-.41-.17-.79-.44-1.06L14.17 0S7.08 6.85 7 7H2v13h16c.83 0 1.54-.5 1.84-1.22l3.02-7.05c.09-.23.14-.47.14-.73V9c0-1.1-.9-2-2-2zM7 18H4V9h3v9zm14-7l-3 7H9V8l4.34-4.34L12 9h9v2z"></path></svg></span><span id="goog-gt-thumbUpIconFilled"><svg width="24" height="24" viewBox="0 0 24 24" focusable="false" class="VIpgJd-yAWNEb-hvhgNd-THI6Vb NMm5M"><path d="M21 7h-6.31l.95-4.57.03-.32c0-.41-.17-.79-.44-1.06L14.17 0S7.08 6.85 7 7v13h11c.83 0 1.54-.5 1.84-1.22l3.02-7.05c.09-.23.14-.47.14-.73V9c0-1.1-.9-2-2-2zM5 7H1v13h4V7z"></path></svg></span></button><button id="goog-gt-thumbDownButton" type="button" class="VIpgJd-yAWNEb-hvhgNd-bgm6sf" title="&#1055;&#1083;&#1086;&#1093;&#1086;&#1081; &#1087;&#1077;&#1088;&#1077;&#1074;&#1086;&#1076;" aria-label="&#1055;&#1083;&#1086;&#1093;&#1086;&#1081; &#1087;&#1077;&#1088;&#1077;&#1074;&#1086;&#1076;" aria-pressed="false"><span id="goog-gt-thumbDownIcon"><svg width="24" height="24" viewBox="0 0 24 24" focusable="false" class="VIpgJd-yAWNEb-hvhgNd-THI6Vb NMm5M"><path d="M3 17h6.31l-.95 4.57-.03.32c0 .41.17.79.44 1.06L9.83 24s7.09-6.85 7.17-7h5V4H6c-.83 0-1.54.5-1.84 1.22l-3.02 7.05c-.09.23-.14.47-.14.73v2c0 1.1.9 2 2 2zM17 6h3v9h-3V6zM3 13l3-7h9v10l-4.34 4.34L12 15H3v-2z"></path></svg></span><span id="goog-gt-thumbDownIconFilled"><svg width="24" height="24" viewBox="0 0 24 24" focusable="false" class="VIpgJd-yAWNEb-hvhgNd-THI6Vb NMm5M"><path d="M3 17h6.31l-.95 4.57-.03.32c0 .41.17.79.44 1.06L9.83 24s7.09-6.85 7.17-7V4H6c-.83 0-1.54.5-1.84 1.22l-3.02 7.05c-.09.23-.14.47-.14.73v2c0 1.1.9 2 2 2zm16 0h4V4h-4v13z"></path></svg></span></button></div></div><div id="goog-gt-votingHiddenPane" class="VIpgJd-yAWNEb-hvhgNd-aXYTce"><form id="goog-gt-votingForm" action="https://translate.googleapis.com/translate_voting?client=te_lib" method="post" target="votingFrame" class="VIpgJd-yAWNEb-hvhgNd-aXYTce"><input type="text" name="sl" id="goog-gt-votingInputSrcLang"><input type="text" name="tl" id="goog-gt-votingInputTrgLang"><input type="text" name="query" id="goog-gt-votingInputSrcText"><input type="text" name="gtrans" id="goog-gt-votingInputTrgText"><input type="text" name="vote" id="goog-gt-votingInputVote"></form><iframe name="votingFrame" frameborder="0" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/saved_resource(4).html"></iframe></div></div></div><script async="" id="xieg6Sie" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/boot.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script><div data-actirise="true" data-hbdbrk-slideup="" id="hbdbrk-slideup"><div data-hbdbrk-parent="true" data-actirise="true" class="nomargin" data-actirise-template="loader" style="min-height: 90px !important;"><div data-hbdbrk="b0404c40-cb65-5fbe-a597-dc06fdfedc2d" data-hbdbrk-name="slide-up" id="id-b0404c40-cb65-5fbe-a597-dc06fdfedc2d-0"><div data-actirise="true" class="head"><span>Ad</span></div><div class="loader-grow"><svg width="120" height="120" viewBox="0 0 120 120" fill="none" xmlns="http://www.w3.org/2000/svg">
    <rect width="120" height="120" rx="32" fill="url(#a)"></rect>
    <g clip-path="url(#b)" fill="#fff">
        <path d="M55.77 52.904 28.9 79.774l11.314 11.314 26.87-26.87L55.77 52.903ZM75.094 91.095v-46.25l16 16.01v30.24h-16ZM75.094 44.905h-46.19v-16h28.75l17.44 16Z"></path>
    </g>
    <defs>
        <radialgradient id="a" cx="0" cy="0" r="1" gradientUnits="userSpaceOnUse" gradientTransform="rotate(-45.74 136.8 38.155) scale(136.837)">
            <stop stop-color="#0093FD"></stop>
            <stop offset=".271" stop-color="#5B71FF"></stop>
            <stop offset=".526" stop-color="#956EFF"></stop>
            <stop offset=".782" stop-color="#F067D8"></stop>
            <stop offset="1" stop-color="#FF7171"></stop>
        </radialgradient>
        <clippath id="b">
            <path fill="#fff" transform="translate(28.904 28.905)" d="M0 0h62.19v62.19H0z"></path>
        </clippath>
    </defs>
</svg>
</div></div></div><div class="close close--rounded"><svg viewBox="0 0 83.6 83.6" xmlns="http://www.w3.org/2000/svg"><path d="M39.3 78.5C17.6 78.5 0 61 0 39.3 0 17.6 17.6 0 39.3 0 61 0 78.5 17.6 78.5 39.3 78.5 61 61 78.5 39.3 78.5" fill="#1D1D1B" opacity="0.7"></path><path d="M21.6 56.9l34.8-34.8M56.4 56.9L21.6 22.1" style="fill: none; stroke: #fff; stroke-linecap: round; stroke-miterlimit: 10; stroke-width: 6.353;"></path></svg></div></div><script async="" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/prebid.2.8.1.js.&#1041;&#1077;&#1079; &#1085;&#1072;&#1079;&#1074;&#1072;&#1085;&#1080;&#1103;"></script><iframe marginwidth="0" marginheight="0" scrolling="no" frameborder="0" id="1c1ba25daf79a38" width="0" height="0" src="./&#1056;&#1077;&#1076;&#1072;&#1082;&#1090;&#1086;&#1088; Tryit &#1086;&#1090; W3Schools_files/saved_resource(5).html" name="__pb_locator__" style="display: none; height: 0px; width: 0px; border: 0px;"></iframe></body></html>
