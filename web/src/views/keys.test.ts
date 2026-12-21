/*
 * Copyright 2026 Maxime Ethier - Consultant en Bioinformatique/Biocomputing Consultant
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import { afterEach, describe, expect, it, vi } from 'vitest';

describe('keys', () => {
  afterEach(() => {
    vi.unstubAllGlobals();
    vi.resetModules();
  });

  it('writes shortcuts with Ctrl outside a Mac', async () => {
    vi.stubGlobal('navigator', { platform: 'Linux x86_64' });
    vi.resetModules();
    const { altShortcut, isShortcut, shortcut } = await import('./keys');
    expect(shortcut('O')).toBe('Ctrl+O');
    expect(altShortcut('1')).toBe('Alt+1');
    expect(isShortcut(new KeyboardEvent('keydown', { ctrlKey: true }))).toBe(true);
    expect(isShortcut(new KeyboardEvent('keydown', { metaKey: true }))).toBe(false);
  });

  it('writes shortcuts with Command on a Mac', async () => {
    vi.stubGlobal('navigator', { platform: 'MacIntel' });
    vi.resetModules();
    const { altShortcut, isShortcut, shortcut } = await import('./keys');
    expect(shortcut('O')).toBe('⌘O');
    expect(altShortcut('1')).toBe('⌥1');
    expect(isShortcut(new KeyboardEvent('keydown', { metaKey: true }))).toBe(true);
    expect(isShortcut(new KeyboardEvent('keydown', { ctrlKey: true }))).toBe(false);
  });
});
